package dev.nunes.url_shortener.repository;

import dev.nunes.url_shortener.model.Link;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LinkRepository extends JpaRepository<Link, Long> {

    Link findByShortUrl(String shortUrl);
}
