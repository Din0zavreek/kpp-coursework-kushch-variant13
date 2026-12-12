package ua.edu.nupp.kpp.server;

import ua.edu.nupp.kpp.server.Models.Request;
import ua.edu.nupp.kpp.server.Models.RequestState;
import ua.edu.nupp.kpp.server.Models.Room;
import ua.edu.nupp.kpp.server.Service.PriorityCalculator;
import ua.edu.nupp.kpp.server.Service.RequestService;
import ua.edu.nupp.kpp.server.Service.RoomService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseworkTest {

    private RequestService requestService;

    @BeforeEach
    void setUp() {
        requestService = new RequestService();
    }

    @Test
    void testPriorityCalculationControlValue() {
        double result = PriorityCalculator.calculate(80.0, 85.0, 74.0);
        assertEquals(80.25, result, 0.001);
    }

    @Test
    void testPriorityCalculationStandardValues() {
        double result = PriorityCalculator.calculate(80.0, 60.0, 100.0);
        assertEquals(78.0, result, 0.001);
    }

    @Test
    void testPriorityCalculationMinimumValues() {
        double result = PriorityCalculator.calculate(0.0, 0.0, 0.0);
        assertEquals(0.0, result, 0.001);
    }

    @Test
    void testPriorityCalculationMaximumValues() {
        double result = PriorityCalculator.calculate(100.0, 100.0, 100.0);
        assertEquals(100.0, result, 0.001);
    }

    @Test
    void testPriorityCalculationNaNThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> PriorityCalculator.calculate(Double.NaN, 50.0, 50.0));
        assertThrows(IllegalArgumentException.class, () -> PriorityCalculator.calculate(50.0, Double.NaN, 50.0));
        assertThrows(IllegalArgumentException.class, () -> PriorityCalculator.calculate(50.0, 50.0, Double.NaN));
    }

    @Test
    void testPriorityCalculationOutOfBoundsThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> PriorityCalculator.calculate(150.0, 50.0, 50.0));
        assertThrows(IllegalArgumentException.class, () -> PriorityCalculator.calculate(-5.0, 50.0, 50.0));
    }

    @Test
    void testValidTransitionNewToAssigned() {
        assertTrue(requestService.isValidStateTransition(RequestState.НОВА, RequestState.ПРИЗНАЧЕНА));
    }

    @Test
    void testValidTransitionAssignedToInProgress() {
        assertTrue(requestService.isValidStateTransition(RequestState.ПРИЗНАЧЕНА, RequestState.В_РОБОТІ));
    }

    @Test
    void testValidTransitionInProgressToCompleted() {
        assertTrue(requestService.isValidStateTransition(RequestState.В_РОБОТІ, RequestState.ВИКОНАНО));
    }

    @Test
    void testInvalidBackwardTransition() {
        assertFalse(requestService.isValidStateTransition(RequestState.В_РОБОТІ, RequestState.НОВА));
    }

    @Test
    void testInvalidJumpTransition() {
        assertFalse(requestService.isValidStateTransition(RequestState.НОВА, RequestState.ВИКОНАНО));
    }

    @Test
    void testRoomValidationEmptyNumberThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            RoomService.validateRoom(new Room(null, "", "Стандарт", 1, "Телевізор"));
        });
    }

    @Test
    void testRoomValidationInvalidFloorThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            RoomService.validateRoom(new Room(null, "105", "Люкс", 0, "Кондиціонер"));
        });
    }

    @Test
    void testRoomValidationEmptyEquipmentThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            RoomService.validateRoom(new Room(null, "105", "Люкс", 2, ""));
        });
    }
}