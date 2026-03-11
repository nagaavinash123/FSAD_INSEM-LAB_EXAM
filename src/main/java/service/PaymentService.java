package service;

import java.util.List;
import model.Payment;

public interface PaymentService {

    public Payment addPayment(Payment payment);

    public List<Payment> getAllPayments();
}
