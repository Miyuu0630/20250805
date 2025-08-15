package com.example.persistence.entity;

import java.util.Date;

public class SmsVerificationCode {
    private Long id;
    private String mobile;
    private String code;
    private Date expireTime;
    private Byte used;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Date getExpireTime() { return expireTime; }
    public void setExpireTime(Date expireTime) { this.expireTime = expireTime; }
    public Byte getUsed() { return used; }
    public void setUsed(Byte used) { this.used = used; }
}
