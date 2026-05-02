package gbcorp.c00.frameforge.app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import gbcorp.c00.frameforge.app.data.dao.BookingDao
import gbcorp.c00.frameforge.app.data.database.converter.Converters
import gbcorp.c00.frameforge.app.data.entity.FRFGBookingEntity

@Database(
    entities = [FRFGBookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FRFGSPRBTDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

