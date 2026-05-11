package com.back.domain.question;

import com.back.domain.answer.Answer;
import com.back.domain.user.SiteUser;
import com.back.global.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Question extends BaseEntity {
    @Column(length=200)
    private String subject;
    @Column(columnDefinition = "TEXT")
    private String content;
    @OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE)
    private List<Answer> answerList;
    @ManyToOne(fetch = FetchType.LAZY)
    private SiteUser author;
    @ManyToMany(fetch = FetchType.LAZY)
    private Set<SiteUser> voter;

    public Question(String subject, String content, SiteUser user) {
        this.subject = subject;
        this.content = content;
        this.author = user;
    }
}
