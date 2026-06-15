package com.project.demo.controller;

import com.project.demo.entity.CargoInformation;
import com.project.demo.service.CargoInformationService;
import com.alibaba.fastjson.JSON;
import com.project.demo.controller.base.BaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;


/**
 * 货物信息：(CargoInformation)表控制层
 *
 */
@RestController
@RequestMapping("/cargo_information")
public class CargoInformationController extends BaseController<CargoInformation, CargoInformationService> {

    /**
     * 货物信息对象
     */
    @Autowired
    public CargoInformationController(CargoInformationService service) {
        setService(service);
    }



    @PostMapping("/add")
    @Transactional
    public Map<String, Object> add(HttpServletRequest request) throws IOException {
        Map<String,Object> paramMap = service.readBody(request.getReader());
        paramMap.entrySet().removeIf(entry -> {
            Object value = entry.getValue();
            return value instanceof String && ((String) value).isEmpty();
        });
        CargoInformation cargo_information = new CargoInformation();
            cargo_information.setWarehouse_name(paramMap.get("warehouse_name")==null?null:String.valueOf(paramMap.get("warehouse_name")));
                            cargo_information.setCargo_number(paramMap.get("cargo_number")==null?null:String.valueOf(paramMap.get("cargo_number")));
                    Map<String, String> mapcargo_number = new HashMap<>();
        mapcargo_number.put("cargo_number",String.valueOf(paramMap.get("cargo_number")));
        List listcargo_number = service.selectBaseList(service.select(mapcargo_number, new HashMap<>()));
        if (listcargo_number.size()>0){
            return error(30000, "字段货物号码内容不能重复");
        }
                    cargo_information.setName_of_goods(paramMap.get("name_of_goods")==null?null:String.valueOf(paramMap.get("name_of_goods")));
                            cargo_information.setClass_nameification_of_goods(paramMap.get("class_nameification_of_goods")==null?null:String.valueOf(paramMap.get("class_nameification_of_goods")));
                            cargo_information.setQuantity_of_goods(paramMap.get("quantity_of_goods")==null?null:Double.valueOf(String.valueOf(paramMap.get("quantity_of_goods"))));
                            cargo_information.setCargo_cover(paramMap.get("cargo_cover")==null?null:String.valueOf(paramMap.get("cargo_cover")));
                            cargo_information.setCargo_introduction(paramMap.get("cargo_introduction")==null?null:String.valueOf(paramMap.get("cargo_introduction")));
                            cargo_information.setReceipt_information_limit_times(paramMap.get("receipt_information_limit_times")==null?null:String.valueOf(paramMap.get("receipt_information_limit_times")));
            cargo_information.setIssue_information_limit_times(paramMap.get("issue_information_limit_times")==null?null:String.valueOf(paramMap.get("issue_information_limit_times")));
                                                                                                cargo_information.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(cargo_information);
        System.out.println("货物信息新增成功");
        return success(1);
    }

    @PostMapping("/set")
    @Transactional
    public Map<String, Object> set(HttpServletRequest request) throws IOException {
        Map<String,String> queryMap = service.readQuery(request);
        Map<String,String> configMap = service.readConfig(request);
        Map<String,Object> paramMap = service.readBody(request.getReader());
        paramMap.entrySet().removeIf(entry -> {
            Object value = entry.getValue();
            return value instanceof String && ((String) value).isEmpty();
        });
        CargoInformation cargo_information = new CargoInformation();
            cargo_information.setWarehouse_name(paramMap.get("warehouse_name")==null?null:String.valueOf(paramMap.get("warehouse_name")));
                    cargo_information.setCargo_number(paramMap.get("cargo_number")==null?null:String.valueOf(paramMap.get("cargo_number")));
                    cargo_information.setName_of_goods(paramMap.get("name_of_goods")==null?null:String.valueOf(paramMap.get("name_of_goods")));
                    cargo_information.setClass_nameification_of_goods(paramMap.get("class_nameification_of_goods")==null?null:String.valueOf(paramMap.get("class_nameification_of_goods")));
                    cargo_information.setQuantity_of_goods(paramMap.get("quantity_of_goods")==null?null:Double.valueOf(String.valueOf(paramMap.get("quantity_of_goods"))));
                    cargo_information.setCargo_cover(paramMap.get("cargo_cover")==null?null:String.valueOf(paramMap.get("cargo_cover")));
                    cargo_information.setCargo_introduction(paramMap.get("cargo_introduction")==null?null:String.valueOf(paramMap.get("cargo_introduction")));
                    cargo_information.setReceipt_information_limit_times(paramMap.get("receipt_information_limit_times")==null?null:String.valueOf(paramMap.get("receipt_information_limit_times")));
            cargo_information.setIssue_information_limit_times(paramMap.get("issue_information_limit_times")==null?null:String.valueOf(paramMap.get("issue_information_limit_times")));
                                    this.setEntity(queryMap,configMap,cargo_information);
        System.out.println("货物信息修改成功");
        return success(1);
    }




}
