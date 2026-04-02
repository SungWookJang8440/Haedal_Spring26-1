package com.example.haedal.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity // User class가 Entity가 된다(User table)
@NoArgsConstructor //생성자에 매개변수가 없음
@Getter
@Setter //이거를 이용해서 private 변수 접근 할 수 있게 해줌
public class User {
    @Id //primary key 설정 + @id 했을떄 jakar~ 써야함
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String bio;

    @Column(name = "joined_at", nullable = false) //DB에서는 "_"사용
    private LocalDateTime joinedAt; // 코드에서는 띄워쓰기부분 대문자 강의자료에서 네이밍 자료 참고

    @Column(name = "image_url")
    private String imageUrl;

//    @OneToMany(mappedBy = "user")
//    private List<Post> posts;
//
//    @OneToMany(mappedBy = "user")
//    private List<Like> likes;
//
//    @OneToMany(mappedBy = "follower")
//    private List<Follow> followings;
//
//    @OneToMany(mappedBy = "following")
//    private List<Follow> followers;

    public User(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.bio = null;
        this.joinedAt = LocalDateTime.now();
        this.imageUrl = null;
    }
}