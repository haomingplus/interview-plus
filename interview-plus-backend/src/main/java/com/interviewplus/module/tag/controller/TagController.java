package com.interviewplus.module.tag.controller;

import com.interviewplus.common.result.Result;
import com.interviewplus.module.tag.service.TagService;
import com.interviewplus.module.tag.vo.TagVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 标签控制器
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@RestController
@RequestMapping("/tags")
@RequiredArgsConstructor
@Tag(name = "标签管理", description = "文章标签相关接口")
public class TagController {

    private final TagService tagService;

    /**
     * 获取所有标签
     *
     * @return 标签列表
     */
    @GetMapping
    @Operation(summary = "获取所有标签", description = "获取全部标签列表")
    public Result<List<TagVO>> getAllTags() {
        List<TagVO> tags = tagService.getAllTags();
        return Result.success(tags);
    }

    /**
     * 获取热门标签
     *
     * @param limit 限制数量
     * @return 热门标签列表
     */
    @GetMapping("/hot")
    @Operation(summary = "获取热门标签", description = "获取热门标签列表")
    public Result<List<TagVO>> getHotTags(
            @Parameter(description = "限制数量") @RequestParam(defaultValue = "20") Integer limit) {
        List<TagVO> tags = tagService.getHotTags(limit);
        return Result.success(tags);
    }
}
