package com.example.Blog.Management.System.Mapper;

import com.example.Blog.Management.System.DTO.BlogCreateReqDto;
import com.example.Blog.Management.System.DTO.BlogCreateRespDto;
import com.example.Blog.Management.System.DTO.BlogUpdateReqDto;
import com.example.Blog.Management.System.DTO.BlogUpdateRespDto;
import com.example.Blog.Management.System.Entity.Blog;

import java.time.LocalDateTime;

public class BlogMapper {

    public static Blog toEntity(BlogCreateReqDto blogCreateReqDto) {
        Blog blog = new Blog();
        blog.setTitle(blogCreateReqDto.getTitle());
        blog.setAuthor(blogCreateReqDto.getAuthor());
        blog.setContent(blogCreateReqDto.getContent());
        blog.setCreatedAt(LocalDateTime.now());
        blog.setUpdatedAt(LocalDateTime.now());
        blog.setDeleted(false);
        return blog;
    }

    public static BlogCreateRespDto toDto(Blog blog) {
        if (blog == null) {
            return null;
        }

        BlogCreateRespDto blogCreateRespDto = new BlogCreateRespDto();

        blogCreateRespDto.setTitle(blog.getTitle());
        blogCreateRespDto.setAuthor(blog.getAuthor());
        blogCreateRespDto.setContent(blog.getContent());
        blogCreateRespDto.setCreatedAt(blog.getCreatedAt());
        blogCreateRespDto.setUpdatedAt(blog.getUpdatedAt());

        return blogCreateRespDto;
    }

    public static BlogUpdateRespDto toUpdateDto(Blog blog) {
        if(blog == null){
            return null;
        }
        BlogUpdateRespDto blogUpdateRespDto = new BlogUpdateRespDto();

        blogUpdateRespDto.setTitle(blog.getTitle());
        blogUpdateRespDto.setAuthor(blog.getAuthor());
        blogUpdateRespDto.setContent(blog.getContent());
        blogUpdateRespDto.setUpdatedAt(blog.getUpdatedAt());

        return blogUpdateRespDto;
    }

}
