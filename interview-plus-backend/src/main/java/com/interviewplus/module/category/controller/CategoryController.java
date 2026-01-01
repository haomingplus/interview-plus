package com.interviewplus.module.category.controller;

import com.interviewplus.common.result.Result;
import com.interviewplus.module.category.service.CategoryService;
import com.interviewplus.module.category.vo.CategoryVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 分类控制器
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
@Tag(name = "分类管理", description = "文章分类相关接口")
public class CategoryController {

    private final CategoryService categoryService;

    /**
     * 获取所有分类
     *
     * @return 分类列表
     */
    @GetMapping
    @Operation(summary = "获取所有分类", description = "获取全部分类列表")
    public Result<List<CategoryVO>> getAllCategories() {
        List<CategoryVO> categories = categoryService.getAllCategories();
        return Result.success(categories);
    }

    /**
     * 获取分类详情
     *
     * @param id 分类ID
     * @return 分类信息
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取分类详情", description = "根据ID获取分类信息")
    public Result<CategoryVO> getCategoryById(
            @Parameter(description = "分类ID") @PathVariable Long id) {
        CategoryVO category = categoryService.getCategoryById(id);
        return Result.success(category);
    }
}
