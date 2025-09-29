package ru.varino.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import lombok.Data;

import java.io.Serializable;

@Named("paginator")
@SessionScoped
@Data
public class Paginator implements Serializable {

    private static final int PAGE_SIZE = 10;
    private int currentPage = 0;

    public int getOffset() {
        return currentPage * PAGE_SIZE;
    }

    public int getPageSize() {
        return PAGE_SIZE;
    }

    public void nextPage(long totalCount) {
        int maxPage = (int) ((totalCount - 1) / PAGE_SIZE);
        if (currentPage < maxPage) {
            currentPage++;
        }
    }

    public void previousPage() {
        if (currentPage > 0) {
            currentPage--;
        }
    }

    public void reset() {
        currentPage = 0;
    }

    public boolean isFirstPage() {
        return currentPage == 0;
    }

    public boolean isLastPage(long totalCount) {
        int maxPage = (int) ((totalCount - 1) / PAGE_SIZE);
        return currentPage >= maxPage;
    }
}
