package com.interviewplus.module.category.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.interviewplus.module.category.entity.Category;
import com.interviewplus.module.category.vo.CategoryVO;

import java.util.List;

/**
 * 分类服务接口
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
public interface CategoryService extends IService<Category> {

    /**
     * 获取所有分类列表
     *
     * @return 分类列表
     */
    List<CategoryVO> getAllCategories();

    /**
     * 获取分类详情
     *
     * @param id 分类ID
     * @return 分类信息
     */
    CategoryVO getCategoryById(Long id);
}
