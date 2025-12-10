-- Insert into publishers
insert into publishers (date_created, date_edited, address, contact_details, name)
values (now(), now(), 'www.bmg.com', 'This is a great service both for recording and music publishing', 'BMG'),
       (now(), now(), 'https://concord.com/', 'They have incredible connections and know many influential people in the music industry', 'Concord');

-- Insert into genres
insert into genres (date_created, date_edited, name, description)
values (now(), now(), 'Soul', 'It is good for your soul'),
       (now(), now(), 'Jazz', 'Jazz hands and careless whispers');