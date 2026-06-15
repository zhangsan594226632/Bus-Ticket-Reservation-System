package com.project.demo.controller;

import com.project.demo.entity.BillInformation;
import com.project.demo.service.BillInformationService;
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
 * 票据信息：(BillInformation)表控制层
 *
 */
@RestController
@RequestMapping("/bill_information")
public class BillInformationController extends BaseController<BillInformation, BillInformationService> {

    /**
     * 票据信息对象
     */
    @Autowired
    public BillInformationController(BillInformationService service) {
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
        BillInformation bill_information = new BillInformation();
            bill_information.setUpload_number(paramMap.get("upload_number")==null?null:String.valueOf(paramMap.get("upload_number")));
                            bill_information.setEmployee_user(paramMap.get("employee_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("employee_user"))));
                            bill_information.setEmployee_work_number(paramMap.get("employee_work_number")==null?null:String.valueOf(paramMap.get("employee_work_number")));
                            bill_information.setEmployee_name(paramMap.get("employee_name")==null?null:String.valueOf(paramMap.get("employee_name")));
                            bill_information.setBill_type(paramMap.get("bill_type")==null?null:String.valueOf(paramMap.get("bill_type")));
                            if (paramMap.get("upload_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("upload_time" )))) {
            String timStr = String.valueOf(paramMap.get("upload_time" ));
            bill_information.setUpload_time(parseToTimestamp(timStr));
        } else {
            bill_information.setUpload_time(null);
        }
                            bill_information.setBills_picture(paramMap.get("bills_picture")==null?null:String.valueOf(paramMap.get("bills_picture")));
                            bill_information.setBills_document(paramMap.get("bills_document")==null?null:String.valueOf(paramMap.get("bills_document")));
                            bill_information.setSpecificss_remarks(paramMap.get("specificss_remarks")==null?null:String.valueOf(paramMap.get("specificss_remarks")));
                        bill_information.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        bill_information.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
                                                                                            bill_information.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(bill_information);
        System.out.println("票据信息新增成功");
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
        BillInformation bill_information = new BillInformation();
            bill_information.setUpload_number(paramMap.get("upload_number")==null?null:String.valueOf(paramMap.get("upload_number")));
                    bill_information.setEmployee_user(paramMap.get("employee_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("employee_user"))));
                    bill_information.setEmployee_work_number(paramMap.get("employee_work_number")==null?null:String.valueOf(paramMap.get("employee_work_number")));
                    bill_information.setEmployee_name(paramMap.get("employee_name")==null?null:String.valueOf(paramMap.get("employee_name")));
                    bill_information.setBill_type(paramMap.get("bill_type")==null?null:String.valueOf(paramMap.get("bill_type")));
                    if (paramMap.get("upload_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("upload_time" )))) {
            String timStr = String.valueOf(paramMap.get("upload_time" ));
            bill_information.setUpload_time(parseToTimestamp(timStr));
        } else {
            bill_information.setUpload_time(null);
        }
                    bill_information.setBills_picture(paramMap.get("bills_picture")==null?null:String.valueOf(paramMap.get("bills_picture")));
                    bill_information.setBills_document(paramMap.get("bills_document")==null?null:String.valueOf(paramMap.get("bills_document")));
                    bill_information.setSpecificss_remarks(paramMap.get("specificss_remarks")==null?null:String.valueOf(paramMap.get("specificss_remarks")));
                bill_information.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        bill_information.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
                                this.setEntity(queryMap,configMap,bill_information);
        System.out.println("票据信息修改成功");
        return success(1);
    }




    /**
     * 修改审核状态
     *
     * @param id          要修改的记录ID
     * @param newState    新的审核状态
     * @return 提示信息：审核成功/失败
     */
    @Transactional
    @GetMapping("/update_examine_state")
    public String updateExamineState(Long id, String newState) throws IOException {
        // 检查传入的状态是否合法
        if (!newState.equals("未审核") && !newState.equals("已通过") && !newState.equals("未通过")) {
            return "非法的审核状态";
        }

        Map<String,String> queryMap = new HashMap<>();
        queryMap.put("id",String.valueOf(id));
        // 根据ID查找记录
        BillInformation bill_information = service.findOne(queryMap);

        if (bill_information!=null) {
            // 更新审核状态
            bill_information.setExamine_state(newState);
            this.setEntity(queryMap,new HashMap<>(),bill_information);

            return "审核成功";
        } else {
            return "审核失败：记录不存在";
        }
    }
}
