package com.example.wordpuzzlegame.data

object LevelRepository {
    val levels: List<Level> = listOf(
        Level(1, listOf('C', 'A', 'T'), listOf("CAT", "ACT", "AT", "TA"), setOf("TAC")),
        Level(2, listOf('D', 'O', 'G'), listOf("DOG", "GOD", "DO", "GO"), setOf("ODD")),
        Level(3, listOf('E', 'A', 'R', 'N'), listOf("EARN", "NEAR", "RAN", "ARE", "EAR"), setOf("NAE")),
        Level(4, listOf('S', 'T', 'O', 'N', 'E'), listOf("STONE", "NOTES", "TONES", "NOTE", "TONE", "ONE"), setOf("ONES")),
        Level(5, listOf('H', 'E', 'A', 'R', 'T'), listOf("HEART", "EARTH", "HEAR", "HEAT", "HAT", "EAR"), setOf("RATE")),
        Level(6, listOf('P', 'L', 'A', 'N', 'E'), listOf("PLANE", "PANEL", "LEAN", "PLAN", "LANE", "PEN"), setOf("PEAL")),
        Level(7, listOf('B', 'R', 'E', 'A', 'D'), listOf("BREAD", "BEARD", "DEAR", "READ", "BEAR", "BAD"), setOf("DARE")),
        Level(8, listOf('L', 'I', 'G', 'H', 'T'), listOf("LIGHT", "HIT", "LIT", "GILT", "TIL", "GIT"), setOf("LIG")),
        Level(9, listOf('C', 'L', 'O', 'U', 'D'), listOf("CLOUD", "COLD", "LOUD", "COULD", "OLD", "COD"), setOf("DUO")),
        Level(10, listOf('S', 'M', 'I', 'L', 'E'), listOf("SMILE", "LIMES", "SLIME", "MILE", "LIME", "SIL"), setOf("ISLE")),
        Level(11, listOf('T', 'R', 'A', 'I', 'N'), listOf("TRAIN", "RAIN", "ANTI", "RANT", "TAR", "ART"), setOf("TINA")),
        Level(12, listOf('B', 'R', 'A', 'V', 'E'), listOf("BRAVE", "BEAVER", "BARE", "BEAR", "RAVE", "BAR"), setOf("AVER")),
        Level(13, listOf('M', 'O', 'U', 'S', 'E'), listOf("MOUSE", "SOME", "MUSE", "USE", "SUE", "SUM"), setOf("EMUS")),
        Level(14, listOf('H', 'O', 'U', 'S', 'E'), listOf("HOUSE", "SHOE", "HOSE", "USE", "SHE", "SUE"), setOf("HUES")),
        Level(15, listOf('P', 'L', 'A', 'N', 'T'), listOf("PLANT", "PLANT", "PLAN", "PANT", "LANT", "ANT"), setOf("PLAT")),
        Level(16, listOf('C', 'R', 'A', 'N', 'E'), listOf("CRANE", "NEAR", "ACRE", "CARE", "RACE", "CAN"), setOf("CANE")),
        Level(17, listOf('W', 'A', 'T', 'E', 'R'), listOf("WATER", "RATE", "TEAR", "WEAR", "WAR", "ARE"), setOf("WART")),
        Level(18, listOf('M', 'U', 'S', 'I', 'C'), listOf("MUSIC", "SUM", "MUS", "SIC", "MIC", "SIM"), setOf("CUM")),
        Level(19, listOf('S', 'O', 'U', 'N', 'D'), listOf("SOUND", "UNDO", "DONS", "SUN", "SOD", "DUN"), setOf("DUS")),
        Level(20, listOf('W', 'O', 'R', 'L', 'D'), listOf("WORLD", "WORD", "LORD", "LOW", "ROW", "OLD"), setOf("DROW")),
    )
}
