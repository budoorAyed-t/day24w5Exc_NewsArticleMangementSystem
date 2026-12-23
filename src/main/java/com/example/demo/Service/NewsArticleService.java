package com.example.demo.Service;

import com.example.demo.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class NewsArticleService {

    ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    public ArrayList<NewsArticle> getAllNewsArticles(){
        return newsArticles;
    }

    public boolean addNewsArticle(NewsArticle newsArticle){
        if (isNewID(newsArticle.getID())){
            newsArticles.add(newsArticle);
            return true;
        }
        return false;
    }

    public boolean updateNewsArticle(String ID, NewsArticle newsArticle){
        for (int i=0; i < newsArticles.size(); i++){
            if (newsArticles.get(i).getID().equals(ID)){
                newsArticles.set(i, newsArticle);
                return true;
            }
        }
        return false;
    }

    public boolean deleteNewsArticle(String ID){
        for (int i=0; i< newsArticles.size(); i++){
            if (newsArticles.get(i).getID().equals(ID)){
                newsArticles.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean publishNewsArticle(String ID){
        for (NewsArticle newsArticle: newsArticles){
            if (newsArticle.getID().equals(ID)){
                if (newsArticle.isPublished()){
                    return false;
                }
                newsArticle.setPublished(true);
                return true;
            }
        }
        return false;
    }

    public ArrayList<NewsArticle> getAllPublishedNewsArticles(){
        ArrayList<NewsArticle> publishedNewsArticles = new ArrayList<>();
        for (NewsArticle newsArticle: newsArticles){
            if (newsArticle.isPublished()){
                publishedNewsArticles.add(newsArticle);
            }
        }
        return publishedNewsArticles;
    }

    public ArrayList<NewsArticle> getNewsArticlesByCategory(String category){
        ArrayList<NewsArticle> newsArticlesInCategory = new ArrayList<>();
        for (NewsArticle newsArticle: newsArticles){
            if (newsArticle.getCategory().equalsIgnoreCase(category)){
                newsArticlesInCategory.add(newsArticle);
            }
        }
        return newsArticlesInCategory;
    }

    private boolean isNewID(String ID){
        for (NewsArticle newsArticle: newsArticles){
            if (newsArticle.getID().equals(ID)){
                return false;
            }
        }
        return true;
    }
}
