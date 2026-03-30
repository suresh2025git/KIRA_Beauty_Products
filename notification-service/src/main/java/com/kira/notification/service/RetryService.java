package com.kira.notification.service;

import com.kira.notification.model.NotificationRetry;
import com.kira.notification.repository.NotificationRetryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RetryService {

    private final NotificationRetryRepository retryRepository;
    private final EmailService emailService;

    private static final int BATCH_SIZE = 100;

    @Scheduled(fixedDelay = 60000) // every 1 min
    public void retryFailedEmails() {

        Pageable pageable = PageRequest.of(0, BATCH_SIZE);
        List<NotificationRetry> retries;

        do {
            retries = retryRepository.findByRetryCountLessThan(3, pageable);

            for (NotificationRetry retry : retries) {
                try {
                    if ("OTP_EVENT".equals(retry.getEventType())) {
                        emailService.sendEmail(retry.getEmail(), "User", "000000");
                    } else {
                        emailService.sendGenericEmail(
                                retry.getEventType(),
                                retry.getEmail(),
                                retry.getData()
                        );
                    }
                    // delete after success
                    retryRepository.delete(retry);
                } catch (Exception e) {
                    // increment retry count safely
                    retry.setRetryCount(retry.getRetryCount() + 1);
                    retryRepository.save(retry);
                }
            }

        } while (!retries.isEmpty()); // loop until no more documents
    }
}