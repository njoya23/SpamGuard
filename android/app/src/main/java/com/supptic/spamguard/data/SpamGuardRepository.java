package com.supptic.spamguard.data;

import com.supptic.spamguard.model.AnalyseRequest;
import com.supptic.spamguard.model.AnalyseResponse;
import com.supptic.spamguard.model.ModeleResponse;
import com.supptic.spamguard.model.SanteResponse;
import com.supptic.spamguard.network.RetrofitClient;
import com.supptic.spamguard.network.SpamGuardApi;

import retrofit2.Call;

public class SpamGuardRepository {

    private final SpamGuardApi api;

    public SpamGuardRepository() {
        api = RetrofitClient.getApi();
    }

    public Call<SanteResponse> checkHealth() {
        return api.checkHealth();
    }

    public Call<AnalyseResponse> analyserSMS(AnalyseRequest request) {
        return api.analyserSMS(request);
    }

    public Call<ModeleResponse> getModele() {
        return api.getModele();
    }
}
