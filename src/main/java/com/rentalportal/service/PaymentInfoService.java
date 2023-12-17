package com.rentalportal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentalportal.model.PaymentInfo;
import com.rentalportal.repository.PaymentInfoRepository;

@Service
public class PaymentInfoService {

	private final PaymentInfoRepository paymentInfoRepository;

	@Autowired
	public PaymentInfoService(PaymentInfoRepository paymentInfoRepository) {
		this.paymentInfoRepository = paymentInfoRepository;
	}

	public List<PaymentInfo> getAllPaymentInfos() {
		return paymentInfoRepository.findAll();
	}

	public PaymentInfo getPaymentInfoById(Long id) {
		Optional<PaymentInfo> optionalPaymentInfo = paymentInfoRepository.findById(id);
		return optionalPaymentInfo.orElse(null);
	}

	public PaymentInfo createPaymentInfo(PaymentInfo paymentInfo) {
		return paymentInfoRepository.save(paymentInfo);
	}

	public PaymentInfo updatePaymentInfo(Long id, PaymentInfo updatedPaymentInfo) {
		Optional<PaymentInfo> optionalPaymentInfo = paymentInfoRepository.findById(id);
		if (optionalPaymentInfo.isPresent()) {
			PaymentInfo existingPaymentInfo = optionalPaymentInfo.get();
			// Update fields based on your requirements
			existingPaymentInfo.setCardNumber(updatedPaymentInfo.getCardNumber());
//            existingPaymentInfo.setExpiryDate(updatedPaymentInfo.getExpiryDate());
			// Update other fields as needed
			return paymentInfoRepository.save(existingPaymentInfo);
		}
		return null; // PaymentInfo with the given id not found
	}

	public void deletePaymentInfo(Long id) {
		paymentInfoRepository.deleteById(id);
	}
}
