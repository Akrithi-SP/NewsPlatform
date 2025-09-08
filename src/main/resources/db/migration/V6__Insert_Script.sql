-- Insert Authors
INSERT IGNORE INTO authors (id, name, description, image) VALUES
(1, 'John Doe', 'Tech enthusiast and writer.', 'john_doe.jpg'),
(2, 'Jane Smith', 'Expert in health and wellness topics.', 'jane_smith.jpg'),
(3, 'Alice Johnson', 'Finance and business expert.', 'alice_johnson.jpg'),
(4, 'Bob Brown', 'Travel blogger and photographer.', 'bob_brown.jpg'),
(5, 'Emily Davis', 'Food critic and chef.', 'emily_davis.jpg'),
(6, 'Michael Wilson', 'Sports analyst and commentator.', 'michael_wilson.jpg'),
(7, 'Sarah Lee', 'Fashion and lifestyle influencer.', 'sarah_lee.jpg'),
(8, 'David Clark', 'Science and technology researcher.', 'david_clark.jpg'),
(9, 'Laura Martinez', 'Education and parenting expert.', 'laura_martinez.jpg'),
(10, 'Chris Taylor', 'Environmentalist and sustainability advocate.', 'chris_taylor.jpg');

-- Insert Categories
INSERT IGNORE INTO categories (id, name, description) VALUES
(1, 'Technology', 'All about the latest in tech.'),
(2, 'Health', 'Health and wellness tips.'),
(3, 'Finance', 'Insights into the world of finance.'),
(4, 'Travel', 'Travel guides and tips.'),
(5, 'Food', 'Delicious recipes and food reviews.'),
(6, 'Sports', 'Latest sports news and analysis.'),
(7, 'Fashion', 'Trends and tips in fashion.'),
(8, 'Science', 'Discoveries and research in science.'),
(9, 'Education', 'Resources for learning and teaching.'),
(10, 'Environment', 'Sustainability and environmental news.');

-- Insert Tags
INSERT IGNORE INTO tag (id, name) VALUES
(1, 'AI'),
(2, 'Fitness'),
(3, 'Programming'),
(4, 'Nutrition'),
(5, 'Travel Tips'),
(6, 'Recipes'),
(7, 'Football'),
(8, 'Fashion Trends'),
(9, 'Space Exploration'),
(10, 'Parenting');

-- Insert Articles
INSERT IGNORE INTO articles (id, title, sub_title, article_image, article_type, description, media_url, category_id, author_id, publish_date) VALUES
(1, 'The Rise of AI', 'How AI is changing the world', 'ai_article.jpg', 'TEXT', 'An in-depth look at AI advancements.', 'https://example.com/ai', 1, 1, '2025-01-01'),
(2, 'Healthy Living Tips', 'Simple ways to stay fit', 'health_tips.jpg', 'TEXT', 'Practical advice for a healthier life.', 'https://example.com/health', 2, 2, '2025-01-02'),
(3, 'Investing 101', 'Basics of stock market investing', 'investing.jpg', 'AUDIO', 'A beginner\'s guide to investing.', 'https://example.com/investing', 3, 3, '2025-01-03'),
(4, 'Top Travel Destinations', 'Must-visit places in 2025', 'travel.jpg', 'VIDEO', 'Explore the best travel spots.', 'https://example.com/travel', 4, 4, '2025-01-04'),
(5, 'Gourmet Recipes', 'Cooking like a pro', 'recipes.jpg', 'FOOD', 'VIDEO', 'recipes for food lovers.', 'https://example.com/recipes', 5, 5, '2025-01-05'),
(6, 'Football World Cup', 'Highlights and analysis', 'football.jpg', 'VIDEO', 'Everything about the latest World Cup.', 'https://example.com/football', 6, 6, '2025-01-06'),
(7, 'Fashion Trends 2025', 'What\'s in and out this year', 'fashion.jpg', 'TEXT', 'Stay updated with the latest trends.', 'https://example.com/fashion', 7, 7, '2025-01-07'),
(8, 'Space Discoveries', 'New findings in space exploration', 'space.jpg', 'TEXT', 'Exciting discoveries in space.', 'https://example.com/space', 8, 8, '2025-01-08'),
(9, 'Parenting Tips', 'Raising happy and healthy kids', 'parenting.jpg', 'AUDIO', 'Helpful advice for parents.', 'https://example.com/parenting', 9, 9, '2025-01-09'),
(10, 'Sustainable Living', 'How to live eco-friendly', 'sustainability.jpg', 'AUDIO', 'Tips for a sustainable lifestyle.', 'https://example.com/sustainability', 10, 10, '2025-01-10');

INSERT INTO article_tag (article_id, tag_id) VALUES
(1, 1),
(1, 3),
(2, 2),
(2, 4),
(3, 1),
(3, 5),
(4, 6),
(4, 5),
(5, 7),
(5, 6),
(6, 8),
(6, 7),
(7, 9),
(7, 8),
(8, 10),
(8, 9),
(9, 2),
(9, 4),
(10, 10),
(1, 2);