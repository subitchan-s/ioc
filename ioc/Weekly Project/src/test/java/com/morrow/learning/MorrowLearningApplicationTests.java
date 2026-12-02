package com.morrow.learning;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MorrowLearningApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void dashboardShowsSeededLearningContent() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Design systems that scale")))
                .andExpect(content().string(containsString("Continue learning")));
    }

    @Test
    void catalogFiltersCoursesByCategory() throws Exception {
        mockMvc.perform(get("/courses").param("category", "Technology"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Java, from first line to API")))
                .andExpect(content().string(org.hamcrest.Matchers.not(containsString("Make your money make sense"))));
    }

        @Test
        void courseClassroomAndInstructorPagesRender() throws Exception {
        mockMvc.perform(get("/courses/1"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Inside the course")));

        mockMvc.perform(get("/courses/1/learn"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("COURSE CONTENT")))
            .andExpect(content().string(containsString("Tokens with intention")));

        mockMvc.perform(get("/instructor"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Course details")));
        }
}