package com.satish.assignment.models

data class VideoFeedList(
    var videoLink : String,
    var videoTitle : String,
    var videoText : String,
    var imageLink : String
)
fun getVideosList() : ArrayList<VideoFeedList> {
    val arrayList = ArrayList<VideoFeedList>().apply {
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4", "MineCraft Short", "Villager Vs Pillageres",""))
        add(VideoFeedList("", "1 vs 1", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=1Hs0RNcQ5Zs32Xo3xl_fo4u7K7_YaRLHF"))
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4", "MineCraft Short", "MineCraft but HeroBrine Gaurds",""))
        add(VideoFeedList("", "1 vs 1", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=1HNlb8xt3zZKfC17iaB1Zhw4xRBfRRTBI"))
        add(VideoFeedList("", "1 vs 2", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=1uDTJz9IHo1IvLwb2vDshmAt-Jn0IJ30T"))
        add(VideoFeedList("", "1 vs 3", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=1tvS5sGiYHzOEe55Q9M4ObphJWyxKi5CY"))
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4", "MineCraft Short", "Villager Prank",""))
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4", "MineCraft Short", "MineCraft Life Hack",""))
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4", "MineCraft Short", "EnderMan",""))
        add(VideoFeedList("", "1 vs 4", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=19YmdmGC_EqGhrKbphEF4604nXbonmDu-"))
        add(VideoFeedList("", "1 vs 5", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=1Md0-nNDSL2L8syFiJR-2Xyow01Feqt9U"))
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4", "MineCraft Short", "Minecraft Copper Update",""))
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4", "MineCraft Short", "MineCraft Villager Meme",""))
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerMeltdowns.mp4", "MineCraft Short", "Copper Golem",""))
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4", "MineCraft Short", "Minecraft Memes",""))
        add(VideoFeedList("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/SubaruOutbackOnStreetAndDirt.mp4", "MineCraft Short", "MineCraft Nostaliga",""))
        add(VideoFeedList("", "1 vs 5", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=1jdUVDanAuWwgAzZ7xHeQe3Fa_CsBFqjw"))
        add(VideoFeedList("", "1 vs 5", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=184HGOs2Q9TAgFitbbU5wGpmSzXHeI3o7"))
        add(VideoFeedList("", "1 vs 5", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=1iqAgm__JxhKjKBbxUSlihJLUzJgDldzQ"))
        add(VideoFeedList("", "1 vs 5", "Hunter Hunt while player tries to defeat dragon","https://drive.google.com/uc?export=view&id=1tIz50vOt0NcFm8Oc11rZh4xJHEDDo9Br"))
    }
    return arrayList
}
