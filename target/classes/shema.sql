-- // 6. Database Schema

-- Doc: 地域Ｍ
CREATE TABLE region_master
(
    rgon_cd      INT PRIMARY KEY,
    rgon_nm      VARCHAR(40),
    delete_flg   CHAR(1) DEFAULT '0',
    rgon_use_typ CHAR(1) DEFAULT '1',
    disp_order   INT
);

-- Doc: 都道府県Ｍ  
CREATE TABLE prefecture_master
(
    prefecture_cd VARCHAR(10) PRIMARY KEY,
    prefecture_nm VARCHAR(50),
    delete_flg    CHAR(1) DEFAULT '0'
);

-- Doc: 問合せ先Ｍ
CREATE TABLE contact_master
(
    ref_cd        VARCHAR(20) PRIMARY KEY,
    ref_nm        VARCHAR(100),
    ref_kn        VARCHAR(200),
    tel_no        VARCHAR(100),
    prefecture_cd VARCHAR(10),
    rgon_cd       INT,
    delete_flg    CHAR(1) DEFAULT '0',
    FOREIGN KEY (prefecture_cd) REFERENCES prefecture_master (prefecture_cd),
    FOREIGN KEY (rgon_cd) REFERENCES region_master (rgon_cd)
);


ALTER TABLE contact_master
    ADD COLUMN url_address VARCHAR(256);



-- Comprehensive dummy data for contact selection screen testing
-- English venue names for international testing environment

-- Region Master Data (Japanese regions + Overseas)
INSERT INTO region_master (rgon_cd, rgon_nm, rgon_use_typ, disp_order) VALUES
                                                                           (1, 'Hokkaido', '1', 1),    -- Hokkaido
                                                                           (2, 'Tohoku', '1', 2),      -- Tohoku
                                                                           (3, 'Kanto', '1', 3),       -- Kanto
                                                                           (4, 'Chubu', '1', 4),       -- Chubu
                                                                           (5, 'Kinki', '1', 5),       -- Kinki/Kansai
                                                                           (6, 'Chugoku', '1', 6),     -- Chugoku
                                                                           (7, 'Shikoku', '1', 7),     -- Shikoku
                                                                           (8, 'Kyushu', '1', 8),      -- Kyushu
                                                                           (9, 'Overseas', '1', 9);    -- Overseas

-- Prefecture Master Data (Major Japanese prefectures)
INSERT INTO prefecture_master (prefecture_cd, prefecture_nm) VALUES
                                                                 ('01', 'Hokkaido'),         -- Hokkaido
                                                                 ('02', 'Aomori'),           -- Aomori
                                                                 ('13', 'Tokyo'),            -- Tokyo
                                                                 ('14', 'Kanagawa'),         -- Kanagawa
                                                                 ('23', 'Aichi'),            -- Aichi
                                                                 ('27', 'Osaka'),            -- Osaka
                                                                 ('28', 'Hyogo'),            -- Hyogo
                                                                 ('34', 'Hiroshima'),        -- Hiroshima
                                                                 ('37', 'Kagawa'),           -- Kagawa
                                                                 ('40', 'Fukuoka'),          -- Fukuoka
                                                                 ('47', 'Okinawa');          -- Okinawa

-- Contact Master Data (English venue names for testing)
INSERT INTO contact_master (ref_cd, ref_nm, ref_kn, tel_no, prefecture_cd, rgon_cd, url_address) VALUES
-- Hokkaido Region
('VENUE001', 'Sapporo Concert Hall', 'サッポロコンサートホール', '011-123-4567', '01', 1, 'https://sapporo-concert.com'),
('VENUE002', 'Hokkaido Cultural Center', 'ホッカイドウブンカセンター', '011-234-5678', '01', 1, 'https://hokkaido-culture.jp'),

-- Tohoku Region
('VENUE003', 'Aomori Civic Center', 'アオモリシビックセンター', '017-345-6789', '02', 2, 'https://aomori-civic.com'),
('VENUE004', 'Tohoku Arts Theater', 'トウホクアーツシアター', '017-456-7890', '02', 2, 'https://tohoku-arts.jp'),

-- Kanto Region
('VENUE005', 'Tokyo International Forum', 'トウキョウインターナショナルフォーラム', '03-1234-5678', '13', 3, 'https://tokyo-forum.co.jp'),
('VENUE006', 'Suntory Hall Tokyo', 'サントリーホールトウキョウ', '03-2345-6789', '13', 3, 'https://suntory-hall.co.jp'),
('VENUE007', 'Yokohama Arena', 'ヨコハマアリーナ', '045-123-4567', '14', 3, 'https://yokohama-arena.co.jp'),
('VENUE008', 'Pacifico Yokohama', 'パシフィコヨコハマ', '045-234-5678', '14', 3, 'https://pacifico.co.jp'),

-- Chubu Region
('VENUE009', 'Nagoya Convention Center', 'ナゴヤコンベンションセンター', '052-123-4567', '23', 4, 'https://nagoya-convention.jp'),
('VENUE010', 'Aichi Arts Theater', 'アイチアーツシアター', '052-234-5678', '23', 4, 'https://aichi-arts.jp'),

-- Kinki Region
('VENUE011', 'Osaka Castle Hall', 'オオサカキャッスルホール', '06-1234-5678', '27', 5, 'https://osaka-castle-hall.com'),
('VENUE012', 'Festival Hall Osaka', 'フェスティバルホールオオサカ', '06-2345-6789', '27', 5, 'https://festival-hall.jp'),
('VENUE013', 'Kobe Convention Center', 'コウベコンベンションセンター', '078-123-4567', '28', 5, 'https://kobe-convention.jp'),

-- Chugoku Region
('VENUE014', 'Hiroshima Cultural Center', 'ヒロシマカルチャラルセンター', '082-123-4567', '34', 6, 'https://hiroshima-culture.jp'),

-- Shikoku Region
('VENUE015', 'Kagawa Prefectural Hall', 'カガワプリフェクチュラルホール', '087-123-4567', '37', 7, 'https://kagawa-hall.jp'),

-- Kyushu Region
('VENUE016', 'Fukuoka Convention Center', 'フクオカコンベンションセンター', '092-123-4567', '40', 8, 'https://fukuoka-convention.jp'),
('VENUE017', 'Marine Messe Fukuoka', 'マリンメッセフクオカ', '092-234-5678', '40', 8, 'https://marine-messe.com'),
('VENUE018', 'Okinawa Convention Center', 'オキナワコンベンションセンター', '098-123-4567', '47', 8, 'https://okinawa-convention.jp'),

-- Overseas
('VENUE019', 'Hawaii Convention Center', 'ハワイコンベンションセンター', '+1-808-123-4567', NULL, 9, 'https://hawaii-convention.com'),
('VENUE020', 'Singapore Expo Hall', 'シンガポールエキスポホール', '+65-1234-5678', NULL, 9, 'https://singapore-expo.com'),

-- Test cases for search functionality
('VENUE021', 'Test Venue Alpha', 'テストベニューアルファ', '03-9999-0001', '13', 3, 'https://test-venue-alpha.com'),
('VENUE022', 'Test Venue Beta', 'テストベニューベータ', '06-9999-0002', '27', 5, 'https://test-venue-beta.com'),
('VENUE023', 'Sample Facility', 'サンプルファシリティ', '011-9999-0003', '01', 1, 'https://sample-facility.com'),

-- URL search test cases (partial match testing)
('VENUE024', 'Search Test Venue One', 'サーチテストベニューワン', '03-8888-0001', '13', 3, 'https://search-test-venue.com'),
('VENUE025', 'Search Test Venue Two', 'サーチテストベニューツー', '06-8888-0002', '27', 5, 'https://venue-search-test.jp'),

-- Phone number search test cases (prefix match testing)
('VENUE026', 'Phone Test Center One', 'フォンテストセンターワン', '03-7777-0001', '13', 3, 'https://phone-test-1.com'),
('VENUE027', 'Phone Test Center Two', 'フォンテストセンターツー', '03-7777-0002', '13', 3, 'https://phone-test-2.com'),

-- Edge cases with NULL URL values
('VENUE028', 'No URL Venue One', 'ノーユーアールエルベニューワン', '03-6666-0001', '13', 3, NULL),
('VENUE029', 'No URL Venue Two', 'ノーユーアールエルベニューツー', '06-6666-0002', '27', 5, NULL),

-- Bulk data for testing 80+ record limit
('VENUE030', 'Bulk Test Venue One', 'バルクテストベニューワン', '03-5555-0001', '13', 3, 'https://bulk-test-1.com'),
('VENUE031', 'Bulk Test Venue Two', 'バルクテストベニューツー', '03-5555-0002', '13', 3, 'https://bulk-test-2.com'),
('VENUE032', 'Bulk Test Venue Three', 'バルクテストベニュースリー', '03-5555-0003', '13', 3, 'https://bulk-test-3.com');

-- Generate additional bulk test data for count > 80 testing
INSERT INTO contact_master (ref_cd, ref_nm, ref_kn, tel_no, prefecture_cd, rgon_cd, url_address)
SELECT
    CONCAT('BULK', LPAD(ROW_NUMBER() OVER(), 3, '0')),
    CONCAT('Bulk Venue ', ROW_NUMBER() OVER()),
    CONCAT('バルクベニュー', ROW_NUMBER() OVER()),
    CONCAT('03-0000-', LPAD(ROW_NUMBER() OVER(), 4, '0')),
    '13',
    3,
    CONCAT('https://bulk-venue-', ROW_NUMBER() OVER(), '.com')
FROM (
         SELECT 1 as n UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5 UNION
         SELECT 6 UNION SELECT 7 UNION SELECT 8 UNION SELECT 9 UNION SELECT 10 UNION
         SELECT 11 UNION SELECT 12 UNION SELECT 13 UNION SELECT 14 UNION SELECT 15 UNION
         SELECT 16 UNION SELECT 17 UNION SELECT 18 UNION SELECT 19 UNION SELECT 20 UNION
         SELECT 21 UNION SELECT 22 UNION SELECT 23 UNION SELECT 24 UNION SELECT 25 UNION
         SELECT 26 UNION SELECT 27 UNION SELECT 28 UNION SELECT 29 UNION SELECT 30 UNION
         SELECT 31 UNION SELECT 32 UNION SELECT 33 UNION SELECT 34 UNION SELECT 35 UNION
         SELECT 36 UNION SELECT 37 UNION SELECT 38 UNION SELECT 39 UNION SELECT 40 UNION
         SELECT 41 UNION SELECT 42 UNION SELECT 43 UNION SELECT 44 UNION SELECT 45 UNION
         SELECT 46 UNION SELECT 47 UNION SELECT 48 UNION SELECT 49 UNION SELECT 50 UNION
         SELECT 51 UNION SELECT 52 UNION SELECT 53 UNION SELECT 54 UNION SELECT 55 UNION
         SELECT 56 UNION SELECT 57 UNION SELECT 58 UNION SELECT 59 UNION SELECT 60
     ) numbers;