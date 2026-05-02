package gbcorp.c00.frameforge.app.di

import androidx.room.Room
import gbcorp.c00.frameforge.app.data.database.FRFGSPRBTDatabase
import org.koin.dsl.module

private const val DB_NAME = "sprbt_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = FRFGSPRBTDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<FRFGSPRBTDatabase>().bookingDao()}

}