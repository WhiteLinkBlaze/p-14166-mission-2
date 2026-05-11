package com.back.domain.answer;

import com.back.domain.question.Question;
import com.back.domain.user.SiteUser;
import com.back.global.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Answer extends BaseEntity {
    @ManyToOne(fetch= FetchType.LAZY)
    private Question question;
    @Column(columnDefinition="TEXT")
    private String content;
    @ManyToOne(fetch=FetchType.LAZY)
    private SiteUser author;
    @ManyToMany(fetch= FetchType.LAZY)
    private Set<SiteUser> voter;

    public Answer(Question question, String content)
    {
        this.question=question;
        this.content=content;
    }
    public Answer(Question question, String content, SiteUser siteUser) {
        this(question,content);
        this.author=siteUser;
    }

}
