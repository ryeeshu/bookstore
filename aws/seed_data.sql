USE bookstore;

INSERT INTO books (isbn, title, author, description, genre, price, quantity, summary)
VALUES
('9780134685991', 'Effective Java', 'Joshua Bloch', 'A practical guide to best practices in Java programming.', 'non-fiction', 45.99, 10, 'A well-known guide to writing robust and maintainable Java code.');

INSERT INTO customers (user_id, name, phone, address, address2, city, state, zipcode)
VALUES
('sampleuser@gmail.com', 'Sample User', '+14125550111', '5000 Forbes Ave', 'Apt 1', 'Pittsburgh', 'PA', '15213');