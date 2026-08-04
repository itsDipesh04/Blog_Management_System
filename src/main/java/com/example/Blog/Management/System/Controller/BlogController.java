package com.example.Blog.Management.System.Controller;

import com.example.Blog.Management.System.DTO.BlogCreateReqDto;
import com.example.Blog.Management.System.DTO.BlogCreateRespDto;
import com.example.Blog.Management.System.DTO.BlogUpdateReqDto;
import com.example.Blog.Management.System.DTO.BlogUpdateRespDto;
import com.example.Blog.Management.System.Service.BlogService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blog")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @PostMapping("/create")
    public ResponseEntity<BlogCreateRespDto> createBlog(
            @Valid @RequestBody BlogCreateReqDto blogCreateReqDto) {

        BlogCreateRespDto blogCreateRespDto = blogService.createBlog(blogCreateReqDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(blogCreateRespDto);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<BlogCreateRespDto> getBlogById(@PathVariable Long id) {
        BlogCreateRespDto blogCreateRespDto = blogService.getBlogById(id);

        if (blogCreateRespDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(blogCreateRespDto);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<BlogCreateRespDto>> getAllBlogs() {
        List<BlogCreateRespDto> blogs = blogService.getAllBlogs();
        return ResponseEntity.ok(blogs);
    }

    @PutMapping("/updateById/{id}")
    public ResponseEntity<BlogUpdateRespDto> updateBlogById(
            @PathVariable Long id,
            @Valid @RequestBody BlogUpdateReqDto blogUpdateReqDto) {

        BlogUpdateRespDto blogUpdateRespDto = blogService.updateBlogById(id, blogUpdateReqDto);
        if (blogUpdateRespDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(blogUpdateRespDto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBlog(@PathVariable Long id) {
        Boolean isDeleted = blogService.deleteBlog(id);
        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted Successfully");
    }

    @PatchMapping("/soft-delete/{id}")
    public ResponseEntity<String> softlyDeleteBlog(@PathVariable Long id) {
        Boolean isSoftDeleted = blogService.deleteBlogSoftly(id);
        if (!isSoftDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Soft Deleted Successfully");
    }
}