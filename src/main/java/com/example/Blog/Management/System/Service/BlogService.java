package com.example.Blog.Management.System.Service;

import com.example.Blog.Management.System.DTO.BlogCreateReqDto;
import com.example.Blog.Management.System.DTO.BlogCreateRespDto;
import com.example.Blog.Management.System.DTO.BlogUpdateReqDto;
import com.example.Blog.Management.System.DTO.BlogUpdateRespDto;
import com.example.Blog.Management.System.Entity.Blog;
import com.example.Blog.Management.System.Exception.DuplicateResourceFoundException;
import com.example.Blog.Management.System.Exception.ResourceNotFoundException;
import com.example.Blog.Management.System.Mapper.BlogMapper;
import com.example.Blog.Management.System.Repository.BlogRepository;
import jakarta.validation.Valid;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BlogService {

    private BlogRepository blogRepository;

    public BlogService(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    public BlogCreateRespDto createBlog(BlogCreateReqDto blogCreateReqDto) {
        Blog blog = BlogMapper.toEntity(blogCreateReqDto);

        if(titleExist(blog)){
            throw new DuplicateResourceFoundException("Title already exist : " + blog.getTitle());
        }

        Blog blogResp =  blogRepository.save(blog);
        return BlogMapper.toDto(blogResp);
    }

    public BlogCreateRespDto getBlogById(Long id) {
        Blog blogRes = blogRepository.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Blog Not Found Id : " + id));
        return BlogMapper.toDto(blogRes);
    }

    public List<BlogCreateRespDto> getAllBlogs() {
        List<Blog> blogList = blogRepository.findAllByDeletedIsFalse();
        return blogList.stream().map(BlogMapper::toDto).toList();
    }

    public Boolean deleteBlogSoftly(Long id) {
        Optional<Blog> existingBlog = blogRepository.findByIdAndDeletedIsFalse(id);
        if(existingBlog.isEmpty()) {
            return null;
        }
        Blog updatedBlog = existingBlog.get();
        updatedBlog.setDeleted(true);
        blogRepository.save(updatedBlog);
        return true;
    }

    public BlogUpdateRespDto updateBlogById(Long id, BlogUpdateReqDto blogUpdateReqDto) {
        Optional<Blog> existingBBlog = blogRepository.findByIdAndDeletedIsFalse(id);
        if(existingBBlog.isEmpty()) {
            return null;
        }
        Blog updatedBlog = existingBBlog.get();
        updatedBlog.setTitle(blogUpdateReqDto.getTitle());
        updatedBlog.setAuthor(blogUpdateReqDto.getAuthor());
        updatedBlog.setContent(blogUpdateReqDto.getContent());
        updatedBlog.setUpdatedAt(LocalDateTime.now());

        Blog BlogResp = blogRepository.save(updatedBlog);

        return BlogMapper.toUpdateDto(BlogResp);
    }


    public Boolean deleteBlog(Long id) {
        boolean isStudent = blogRepository.existsById(id);
        if(!isStudent) {
            return false;
        }
        blogRepository.deleteById(id);
        return true;
    }

    private boolean titleExist(Blog blog) {
        return blogRepository.existsByTitle(blog.getTitle());
    }
}
