package com.nt.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("linfo")
@Data
public class LabTestsInfo {

    @Value("${lab.bpPrice}")
    private float bloodProfilePrice;

    @Value("${lab.rtpcrPrice}")
    private float rtpcrPrice;        

    @Value("${lab.echo2DPrice}")
    private float echo2DPrice;

    // ✅ Getters
    public float getBloodProfilePrice() {
        return bloodProfilePrice;
    }

    public float getRtpcrPrice() {
        return rtpcrPrice;
    }

    public float getEcho2DPrice() {
        return echo2DPrice;
    }

    // ✅ Setters
    public void setBloodProfilePrice(float bloodProfilePrice) {
        this.bloodProfilePrice = bloodProfilePrice;
    }

    public void setRtpcrPrice(float rtpcrPrice) {
        this.rtpcrPrice = rtpcrPrice;
    }

    public void setEcho2DPrice(float echo2DPrice) {
        this.echo2DPrice = echo2DPrice;
    }

    @Override
    public String toString() {
        return "LabTestsInfo [bloodProfilePrice=" + bloodProfilePrice + 
               ", rtpcrPrice=" + rtpcrPrice + 
               ", echo2DPrice=" + echo2DPrice + "]";
    }
}
