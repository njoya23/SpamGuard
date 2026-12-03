package com.supptic.spamguard.viewmodel;

import androidx.lifecycle.ViewModel;

import com.supptic.spamguard.data.SpamGuardRepository;

public class SpamGuardViewModel extends ViewModel {

    private final SpamGuardRepository repository;

    public SpamGuardViewModel() {
        repository = new SpamGuardRepository();
    }

    public SpamGuardRepository getRepository() {
        return repository;
    }
}