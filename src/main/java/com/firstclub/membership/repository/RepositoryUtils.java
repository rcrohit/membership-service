package com.firstclub.membership.repository;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class RepositoryUtils {

    public LocalDate today() {

        return LocalDate.now();

    }

}
