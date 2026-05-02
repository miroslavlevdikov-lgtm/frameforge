package gbcorp.c00.frameforge.app.data.repository

import gbcorp.c00.frameforge.app.data.dao.BookingDao
import gbcorp.c00.frameforge.app.data.entity.FRFGBookingEntity
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class FRFGBookingRepository(
    private val bookingDao: BookingDao,
    private val coroutineDispatcher: CoroutineDispatcher,
) {
    fun observeAll(): Flow<List<FRFGBookingEntity>> {
        return bookingDao.observeAll()
    }

    suspend fun save(bookingEntity: FRFGBookingEntity) {
        return withContext(coroutineDispatcher) {
            bookingDao.save(bookingEntity)
        }
    }

    suspend fun deleteByBookingNumber(bookingNumber: String) {
        withContext(coroutineDispatcher) {
            bookingDao.deleteByBookingNumber(bookingNumber)
        }
    }
}