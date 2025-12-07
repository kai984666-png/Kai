-- 初始化票务数据
USE ticket_platform;

INSERT INTO `ticket` (`title`, `category`, `date`, `location`, `price`, `image`, `description`, `is_hot`, `is_flash_sale`) VALUES
('经典话剧《雷雨》', 'drama', '2023-12-15', '北京国家大剧院', 280.00, 'https://p2.ssl.qhimgs1.com/t04c3c03ee0044dfb9c.jpg', '曹禺经典话剧，讲述了一个家庭的爱恨情仇。', 1, 1),
('周杰伦2023演唱会', 'concert', '2023-11-20', '上海体育场', 580.00, 'https://p0.ssl.qhimgs1.com/t017bfafb9cec08b874.jpg', '周杰伦2023巡回演唱会，经典歌曲一次听够。', 1, 0),
('中超联赛：北京国安 vs 上海申花', 'sports', '2023-11-25', '北京工人体育场', 120.00, 'http://5b0988e595225.cdn.sohucs.com/images/20171223/dfb2da5cf90649ff8c27b5a074d3e525.jpeg', '中超焦点战，京沪德比激情上演。', 0, 1),
('草莓音乐节2023', 'festival', '2023-12-01', '成都国际非遗博览园', 320.00, 'http://5b0988e595225.cdn.sohucs.com/images/20170720/e77a78a7eec04d628cdf1c02b8bedeed.gif', '年度音乐盛典，众多知名乐队和歌手参与。', 1, 0),
('李诞脱口秀专场', 'talk', '2023-11-18', '广州大剧院', 180.00, 'https://p3.ssl.qhimgs1.com/t046ae0ad53eb4fc459.jpg', '李诞个人脱口秀专场，笑料不断。', 0, 1),
('德云社相声专场', 'comedy', '2023-11-22', '天津德云社剧场', 150.00, 'https://p1.ssl.qhimgs1.com/t04d97faf013811a98b.jpg', '德云社经典相声专场，郭德纲、于谦领衔。', 0, 0),
('儿童剧《白雪公主》', 'other', '2023-11-30', '上海儿童艺术剧场', 100.00, 'https://image.huanghepiao.com/images/upload/20190802/15647150148075.jpg', '经典童话改编儿童剧，适合全家观看。', 0, 0),
('芭蕾舞剧《天鹅湖》', 'other', '2023-12-10', '广州大剧院', 380.00, 'https://img.pconline.com.cn/images/upload/upc/tx/photoblog/1007/12/c7/4493472_4493472_1278915807265_mthumb.jpg', '俄罗斯经典芭蕾舞剧，世界顶级舞团演出。', 1, 0);



