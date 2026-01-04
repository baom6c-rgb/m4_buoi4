package com.codegym.health.service;

import com.codegym.health.model.HealthForm;

public interface IHealthService {
    void save(HealthForm form);
    HealthForm get();
}
