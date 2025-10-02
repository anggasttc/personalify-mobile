package app.vercel.personalify.data

object DummyData {

    fun getTopArtists(): List<Artist> {
        return listOf(
            Artist(
                "1DjZI46mVZZZYmmmygRnTw", "Reality Club",
                "https://i.scdn.co/image/ab6761610000e5ebd9a9a4eb30f0a26c250e47e1",
                listOf("indonesian indie"),
                67
            ),
            Artist(
                "2DDfSj2dukX0wA8Xe0pk1N", "Murphy Radio",
                "https://i.scdn.co/image/ab6761610000e5ebe7af2b888cf4bb95104a1ccd",
                listOf("math rock", "midwest emo", "post-rock", "indonesian indie"),
                43
            ),
            Artist(
                "2obLLc4blv37GYbFwqyE3t", "eleventwelfth",
                "https://i.scdn.co/image/ab6761610000e5eb0f0850c5b3c4c0ce25dfa08f",
                listOf("midwest emo", "math rock", "indonesian indie"),
                47
            ),
            Artist(
                "0Yu8Me9Dyw0KYL0Gg1uWSA", "COLORCODE",
                "https://i.scdn.co/image/ab6761610000e5eb79e91032a25fb87ae095edaf",
                listOf("midwest emo", "pop punk", "math rock"),
                48
            ),
            Artist(
                "6VIUbb5oBJPnm2gcYMFBUR", "JYOCHO",
                "https://i.scdn.co/image/ab6761610000e5eb7d0af8bbaf9e9be6cc5b72b3",
                listOf("math rock", "japanese indie", "j-rock", "midwest emo"),
                34
            ),
            Artist(
                "1T7oAKo10EwQ2XmK7raEi4", "Beijing Connection",
                "https://i.scdn.co/image/ab6761610000e5ebb9a20609882d6dd1cff5b859",
                listOf("midwest emo", "math rock"),
                37
            ),
            Artist(
                "6OrXXlULRd9rXVeFIzLbFr", "Girl and Her Bad Mood",
                "https://i.scdn.co/image/ab6761610000e5ebbac76b22139f3621b1ed1291",
                listOf("dream pop", "indonesian indie", "midwest emo", "shoegaze", "math rock", "indonesian indie rock"),
                34
            ),
            Artist(
                "72yq9MsalBeEYQGLELvlhE", "Enjoy Drink",
                "https://i.scdn.co/image/ab6761610000e5eb96d5d8dc511ab29ceaf1dd24",
                listOf("midwest emo", "pop punk"),
                34
            ),
            Artist(
                "18M3FuxxZ6ttzJzBJ0W5mU", "Noire",
                "https://i.scdn.co/image/ab6761610000e5eb09e4fc5839d336367e4f3b74",
                listOf("screamo", "spoken word"),
                20
            ),
            Artist(
                "5ABfpj7Z00wfPiv2uW4MFm", "Knuckle Puck",
                "https://i.scdn.co/image/ab6761610000e5eb45ce1bca573e722784725410",
                listOf("pop punk", "midwest emo", "punk"),
                51
            )
        )
    }

    fun getTopTracks(): List<Track> {
        return listOf(
            Track(
                "6TjmsnmuqY3oXUiT3mW4kx", "I'll Do It Myself",
                listOf("Reality Club"),
                "Who Knows Where Life Will Take You?",
                "https://i.scdn.co/image/ab67616d0000b273a19a65e2d6d9343557a418d6",
                45
            ),
            Track(
                "1vIjNW49tdoICOsZjPnNo2", "Shut Up, Behave",
                listOf("Reality Club"),
                "Who Knows Where Life Will Take You?",
                "https://i.scdn.co/image/ab67616d0000b273a19a65e2d6d9343557a418d6",
                44
            ),
            Track(
                "1X2xpvSiDFg4e3yAOJ706A", "Close to You/Jauh",
                listOf("Reality Club"),
                "Who Knows Where Life Will Take You?",
                "https://i.scdn.co/image/ab67616d0000b273a19a65e2d6d9343557a418d6",
                56
            ),
            Track(
                "56kY65WwSloQlO3WJGfVRK", "Now I'm a Diplomat",
                listOf("Reality Club"),
                "Who Knows Where Life Will Take You?",
                "https://i.scdn.co/image/ab67616d0000b273a19a65e2d6d9343557a418d6",
                51
            ),
            Track(
                "51fFpteSvkznbb6zGW0pEi", "Lost Myself in Reveries",
                listOf("Reality Club"),
                "Who Knows Where Life Will Take You?",
                "https://i.scdn.co/image/ab67616d0000b273a19a65e2d6d9343557a418d6",
                45
            ),
            Track(
                "46iRdDS625e2RGwB86DIjT", "Finding a Catholic Man to Love the Love of My Life",
                listOf("Reality Club"),
                "Who Knows Where Life Will Take You?",
                "https://i.scdn.co/image/ab67616d0000b273a19a65e2d6d9343557a418d6",
                56
            ),
            Track(
                "33CcpRNyNuMyFUjuBhKDph", "Does It Happen?",
                listOf("Reality Club"),
                "Who Knows Where Life Will Take You?",
                "https://i.scdn.co/image/ab67616d0000b273a19a65e2d6d9343557a418d6",
                45
            ),
            Track(
                "3IZQu5fSUB3WRSxkA0VTOS", "Where the Sea Sleeps",
                listOf("COLORCODE"),
                "Where the Sea Sleeps // All Is Gone",
                "https://i.scdn.co/image/ab67616d0000b27315b3e4cc85546a7768dba322",
                44
            ),
            Track(
                "6hTQy7BnelTXdWhsrru9uL", "The last amazing grass",
                listOf("Beijing Connection"),
                "You are the best thing to come out of the end of the world for me",
                "https://i.scdn.co/image/ab67616d0000b273658c164abc53dda2f3964f22",
                33
            ),
            Track(
                "2jdOCE7fMFLDatO7qKABID", "Losing Passion",
                listOf("COLORCODE"),
                "Check My Sanity",
                "https://i.scdn.co/image/ab67616d0000b2738faf1b2899dc896e5ceca7ad",
                45
            )
        )
    }

    fun getTopGenres(): List<Genre> {
        return listOf(
            Genre("midwest emo", 8, listOf("Murphy Radio", "eleventwelfth", "COLORCODE", "JYOCHO", "Beijing Connection", "Girl and Her Bad Mood", "Enjoy Drink", "Knuckle Puck")),
            Genre("math rock", 6, listOf("Murphy Radio", "eleventwelfth", "COLORCODE", "JYOCHO", "Beijing Connection", "Girl and Her Bad Mood")),
            Genre("indonesian indie", 4, listOf("Reality Club", "Murphy Radio", "eleventwelfth", "Girl and Her Bad Mood")),
            Genre("pop punk", 3, listOf("COLORCODE", "Enjoy Drink", "Knuckle Puck")),
            Genre("post-rock", 1, listOf("Murphy Radio")),
            Genre("japanese indie", 1, listOf("JYOCHO")),
            Genre("j-rock", 1, listOf("JYOCHO")),
            Genre("dream pop", 1, listOf("Girl and Her Bad Mood")),
            Genre("shoegaze", 1, listOf("Girl and Her Bad Mood")),
            Genre("indonesian indie rock", 1, listOf("Girl and Her Bad Mood"))
        )
    }
}