package com.webczw.my.crm.util;

import com.webczw.my.crm.vo.ResultVO;

public class ResultUtils {
    public static <T> ResultVO<T> success(T data) {
        ResultVO<T> resultVO = new ResultVO<T>();
        resultVO.setData(data);
        resultVO.setStatus(ResultVO.SUCCESS);
        resultVO.setTimestamp(System.currentTimeMillis());
        return resultVO;
    }

    public static <T> ResultVO<T> fail(String code, String msg, T data) {
        ResultVO<T> resultVO = new ResultVO<T>();
        resultVO.setCode(code);
        resultVO.setMsg(msg);
        resultVO.setData(data);
        resultVO.setStatus(ResultVO.FAIL);
        resultVO.setTimestamp(System.currentTimeMillis());
        return resultVO;
    }
}
