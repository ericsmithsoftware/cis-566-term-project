package scraper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ForkJoinPool;

public class ConcurrentSiteScraper {

    private final List<String> visitedLinks = Collections.synchronizedList(new ArrayList<>());
    private ForkJoinPool threadPool;

    public ConcurrentSiteScraper(int maxThreads) {
        threadPool = new ForkJoinPool(maxThreads);
    }

    public void init(String[] urlList, int maxDepth) {
        for(String url : urlList){
            PageScraper ps = new PageScraper(this, url, url, 0, maxDepth);
            threadPool.invoke(ps);
        }
    }

    public ForkJoinPool getThreadPool(){
        return threadPool;
    }
    public boolean hasVisited(String url){
        return visitedLinks.contains(url);
    }
    public void addVisitedLink(String url){
        visitedLinks.add(url);
    }
}