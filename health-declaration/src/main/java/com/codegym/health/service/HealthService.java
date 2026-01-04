package com.codegym.health.service;

import com.codegym.health.model.HealthForm;

public class HealthService implements IHealthService {

    private HealthForm savedForm;

    @Override
    public void save(HealthForm form) {
        this.savedForm = form;
    }

    @Override
    public HealthForm get() {
        return savedForm;
    }
}
