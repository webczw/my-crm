package com.webczw.my.crm.vo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultVO <T>{
    public static final int SUCCESS = 0;
    public static final int FAIL = 1;
    private int status;
    private T data;
    private String code;
    private String msg;
    private Long timestamp;
}
