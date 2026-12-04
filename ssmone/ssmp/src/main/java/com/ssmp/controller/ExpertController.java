package com.ssmp.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ssmp.bean.Expert;
import com.ssmp.bean.Question;
import com.ssmp.bean.Reserve;
import com.ssmp.bean.Result;
import com.ssmp.service.ExpertService;
import com.ssmp.service.QuestionService;
import com.ssmp.service.ReserveService;
import com.ssmp.vo.ExpertVO;
import com.ssmp.vo.QuestionVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 专家指导相关接口
 *
 * 前端请求的是 /api/expert/**，vite 代理会把 /api 改写成 /ssmp，
 * 所以这里 @RequestMapping("expert") 实际地址是 /ssmp/expert/**
 *
 * 一共 8 个接口：
 *   GET  /expert/list                 专家列表（专家指导页右侧用）
 *   GET  /expert/page                 专家分页（专家一览页用）
 *   GET  /expert/query/{id}           查一个专家
 *   GET  /expert/qa/list              所有问答
 *   GET  /expert/qa/search/{key}      按关键字搜问答
 *   GET  /expert/qa/{id}              问答详情
 *   POST /expert/qa/add               提交提问
 *   POST /expert/appointment          提交线下预约
 */
@RestController
@RequestMapping("expert")
public class ExpertController {

    @Autowired
    private ExpertService expertService;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private ReserveService reserveService;

    // ==================== 下面是两个“翻译”小工具 ====================
    // 数据库字段名和前端页面用的名字不一样，所以统一在这里转一次，页面就不用改

    /** 一个 Expert → ExpertVO */
    private ExpertVO toExpertVO(Expert e) {
        ExpertVO vo = new ExpertVO();
        vo.setId(e.getUserName());      // user_name   → id
        vo.setName(e.getRealName());    // real_name   → name
        vo.setTitle(e.getPosition());   // position    → title
        vo.setSpecialty(e.getProfession()); // profession → specialty
        vo.setPhone(e.getPhone());
        vo.setCompany(e.getBelong());   // belong      → company
        return vo;
    }

    /** 一串 Expert → 一串 ExpertVO */
    private List<ExpertVO> toExpertVOs(List<Expert> list) {
        List<ExpertVO> result = new ArrayList<>();
        for (Expert e : list) {
            result.add(toExpertVO(e));
        }
        return result;
    }

    /** 一个 Question → QuestionVO */
    private QuestionVO toQuestionVO(Question q) {
        QuestionVO vo = new QuestionVO();
        vo.setId(q.getId());
        vo.setTitle(q.getTitle());
        vo.setQuestion(q.getQuestion());
        vo.setAnswer(q.getAnswer());
        vo.setAsker(q.getQuestioner());     // questioner  → asker
        vo.setExpertName(q.getExpertName());
        vo.setPlantName(q.getPlantName());
        vo.setPhone(q.getPhone());
        vo.setStatus(q.getStatus());
        return vo;
    }

    /** 一串 Question → 一串 QuestionVO */
    private List<QuestionVO> toQuestionVOs(List<Question> list) {
        List<QuestionVO> result = new ArrayList<>();
        for (Question q : list) {
            result.add(toQuestionVO(q));
        }
        return result;
    }

    // ==================== 1. 专家列表（不分页） ====================

    /**
     * 专家指导页右侧那一列用这个接口
     * 地址：GET /expert/list?keyword=张   （keyword 可以不传）
     */
    @GetMapping("/list")
    public Result list(@RequestParam(value = "keyword", required = false) String keyword) {
        QueryWrapper<Expert> wrapper = new QueryWrapper<>();
        // 有关键字才加模糊查询：姓名 或者 从事专业 里包含它
        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.like("real_name", keyword.trim())
                   .or()
                   .like("profession", keyword.trim());
        }
        List<Expert> experts = expertService.list(wrapper);
        return Result.success(toExpertVOs(experts));   // 返回的 obj 是数组
    }

    // ==================== 2. 专家分页（专家一览页） ====================

    /**
     * 地址：GET /expert/page?page=1&size=5&keyword=
     * 返回的 obj 是 { list: [...], total: 总数 }，正好对上 el-pagination 需要的两个值
     */
    @GetMapping("/page")
    public Result page(@RequestParam(value = "page", defaultValue = "1") Integer page,
                       @RequestParam(value = "size", defaultValue = "5") Integer size,
                       @RequestParam(value = "keyword", required = false) String keyword) {
        // Page 是 MyBatis-Plus 的分页对象，第一个参数是第几页，第二个是每页几条
        Page<Expert> pageObj = new Page<>(page, size);

        QueryWrapper<Expert> wrapper = new QueryWrapper<>();
        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.like("real_name", keyword.trim())
                   .or()
                   .like("profession", keyword.trim());
        }

        Page<Expert> result = expertService.page(pageObj, wrapper);

        Map<String, Object> data = new HashMap<>();
        data.put("list", toExpertVOs(result.getRecords()));  // 当前这一页的数据
        data.put("total", result.getTotal());                // 总条数
        return Result.success(data);
    }

    // ==================== 3. 查一个专家 ====================

    /** 地址：GET /expert/query/gaoge */
    @GetMapping("/query/{id}")
    public Result query(@PathVariable("id") String id) {
        Expert expert = expertService.getById(id);
        if (expert == null) {
            return Result.fail(404, "没有找到这个专家");
        }
        return Result.success(toExpertVO(expert));
    }

    // ==================== 4. 问答列表 ====================

    /** 地址：GET /expert/qa/list  →  obj 是数组，按新到旧排列 */
    @GetMapping("/qa/list")
    public Result qaList() {
        QueryWrapper<Question> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("id");   // 新提问的排前面
        return Result.success(toQuestionVOs(questionService.list(wrapper)));
    }

    // ==================== 5. 按关键字搜索问答 ====================

    /** 地址：GET /expert/qa/search/苹果 */
    @GetMapping("/qa/search/{key}")
    public Result qaSearch(@PathVariable("key") String key) {
        QueryWrapper<Question> wrapper = new QueryWrapper<>();
        if (key != null && !key.trim().isEmpty()) {
            wrapper.like("question", key.trim())
                   .or()
                   .like("title", key.trim());
        }
        wrapper.orderByDesc("id");
        return Result.success(toQuestionVOs(questionService.list(wrapper)));
    }

    // ==================== 6. 问答详情 ====================

    /** 地址：GET /expert/qa/108 */
    @GetMapping("/qa/{id}")
    public Result qaDetail(@PathVariable("id") Integer id) {
        Question question = questionService.getById(id);
        if (question == null) {
            return Result.fail(404, "这条问答不存在");
        }
        return Result.success(toQuestionVO(question));
    }

    // ==================== 7. 提交提问 ====================

    /**
     * 地址：POST /expert/qa/add?expertId=gaoge&title=标题&content=内容&cropName=苹果&phone=138...&questioner=wyn3
     * 前端 services/expert.js 里是用 params 传的，所以后面都按 @RequestParam 接
     */
    @PostMapping("/qa/add")
    public Result qaAdd(@RequestParam(value = "expertId", required = false) String expertId,
                        @RequestParam(value = "title", required = false) String title,
                        @RequestParam(value = "content", required = false) String content,
                        @RequestParam(value = "cropName", required = false) String cropName,
                        @RequestParam(value = "phone", required = false) String phone,
                        @RequestParam(value = "questioner", required = false) String questioner) {

        // 简单校验：没选专家就不给提交
        if (expertId == null || expertId.trim().isEmpty()) {
            return Result.fail(400, "请先选择一个专家再提问");
        }

        Question question = new Question();
        question.setExpertName(expertId.trim());
        // 没有登录就记成“游客”
        question.setQuestioner(questioner == null || questioner.trim().isEmpty() ? "游客" : questioner.trim());
        question.setPhone(phone);
        question.setPlantName(cropName);
        question.setTitle(title);
        question.setQuestion(content);
        question.setStatus(0);      // 0 = 等专家回答

        questionService.save(question);   // 插入数据库
        return Result.success("提问成功");
    }

    // ==================== 8. 提交线下预约 ====================

    /**
     * 地址：POST /expert/appointment?expertId=gaoge&address=...&crop=...&cropDetail=...
     *                      &cropCondition=...&soilCondition=...&area=...&phone=...&consultant=...
     */
    @PostMapping("/appointment")
    public Result appointment(@RequestParam(value = "expertId", required = false) String expertId,
                              @RequestParam(value = "address", required = false) String address,
                              @RequestParam(value = "crop", required = false) String crop,
                              @RequestParam(value = "cropDetail", required = false) String cropDetail,
                              @RequestParam(value = "cropCondition", required = false) String cropCondition,
                              @RequestParam(value = "soilCondition", required = false) String soilCondition,
                              @RequestParam(value = "area", required = false) String area,
                              @RequestParam(value = "phone", required = false) String phone,
                              @RequestParam(value = "consultant", required = false) String consultant) {

        if (expertId == null || expertId.trim().isEmpty()) {
            return Result.fail(400, "请先选择一个专家再预约");
        }

        Reserve reserve = new Reserve();
        reserve.setExpertName(expertId.trim());
        reserve.setQuestioner(consultant);          // 咨询者
        reserve.setArea(area);                      // 面积
        reserve.setAddress(address);                // 地址
        reserve.setPlantName(crop);                 // 种植作物
        reserve.setSoilCondition(soilCondition);    // 土壤条件
        reserve.setPlantCondition(cropCondition);   // 作物条件
        reserve.setPlantDetail(cropDetail);         // 作物详细信息
        reserve.setPhone(phone);
        reserve.setStatus(0);                       // 0 = 待处理

        reserveService.save(reserve);   // 插入数据库
        return Result.success("预约成功");
    }
}