package dev.ai.booking.mcp;

import dev.ai.booking.model.Booking;
import dev.ai.booking.model.Category;
import dev.ai.booking.service.BookingService;
import io.quarkiverse.mcp.server.Tool;
import io.quarkiverse.mcp.server.ToolArg;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class BookingTools {

    private static final String NOT_AUTHENTICATED = "Usuário não identificado. Não é possível acessar reservas.";

    @Inject
    BookingService bookingService;

    @Inject
    SecurityIdentity identity;

    @Tool(description = "Lista todas as reservas do usuário logado, sem precisar de um número de reserva.")
    public String getMyBookings() {
        if (identity.isAnonymous()) {
            return NOT_AUTHENTICATED;
        }
        var bookings = bookingService.findBookingsByCustomer(currentUser());
        if (bookings.isEmpty()) {
            return "Nenhuma reserva encontrada para o usuário logado.";
        }
        return bookings.stream().map(Booking::toString).toList().toString();
    }

    @Tool(description = "Obtém os detalhes completos de uma reserva do usuário logado com base em seu número de identificação (bookingId).")
    public String getBookingDetails(@ToolArg long bookingId) {
        if (identity.isAnonymous()) {
            return NOT_AUTHENTICATED;
        }
        return bookingService.getBookingDetails(bookingId, currentUser())
                .map(Booking::toString)
                .orElse("Reserva com id " + bookingId + " não encontrada para o usuário logado.");
    }

    @Tool(description = "Cancela uma reserva do usuário logado com base no seu ID (bookingId).")
    public String cancelBooking(@ToolArg long bookingId) {
        if (identity.isAnonymous()) {
            return NOT_AUTHENTICATED;
        }
        return bookingService.cancelBooking(bookingId, currentUser())
                .map(booking -> "Reserva " + bookingId + " cancelada com sucesso. Status atual: " + booking.status())
                .orElse("Não foi possível cancelar a reserva com id " + bookingId + ". Ela não existe ou não pertence ao usuário logado.");
    }

    @Tool(description = "Lista todos os pacotes disponíveis em uma categoria específica (ex: ADVENTURE, TREASURES).")
    public String listPackagesByCategory(@ToolArg Category category) {
        var packages = bookingService.findPackagesByCategory(category);
        if (packages.isEmpty()) {
            return "Nenhum pacote encontrado para a categoria: " + category;
        }
        return "Pacotes encontrados na categoria " + category + ": " + packages.stream().map(Booking::destination).toList();
    }

    private String currentUser() {
        return identity.getPrincipal().getName();
    }
}
