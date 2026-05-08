package com.back.domain.answer;

import com.back.domain.question.Question;
import com.back.domain.user.SiteUser;
import com.back.global.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
