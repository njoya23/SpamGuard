package com.supptic.spamguard.network;

import retrofit2.Call;
import com.supptic.spamguard.model.SanteResponse;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import retrofit2.http.Path;
import com.supptic.spamguard.model.AnalyseRequest;
import com.supptic.spamguard.model.AnalyseResponse;
import com.supptic.spamguard.model.ModeleResponse;
public interface SpamGuardApi {
    @GET("api/sante")
    Call<SanteResponse> checkHealth();
    @POST("api/analyser")
    Call<AnalyseResponse> analyserSMS(@Body AnalyseRequest request);
    @GET("api/modele")
    Call<ModeleResponse> getModele();
}