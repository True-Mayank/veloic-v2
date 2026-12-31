package com.veloic.music.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FolderDao {
    @Query("SELECT * FROM folders")
    fun observeFolders(): Flow<List<FolderEntity>>

    @Query("SELECT * FROM folders")
    suspend fun getAll(): List<FolderEntity>

    @Query("SELECT * FROM folders WHERE isExcluded = 0")
    suspend fun getIncludedFolders(): List<FolderEntity>

    @Insert(onConflict = androidx.room.OnConflictStrategy.REPLACE)
    suspend fun insert(folder: FolderEntity)

    @Query("UPDATE folders SET isExcluded = :excluded WHERE path = :path")
    suspend fun setExcluded(path: String, excluded: Boolean)

    @Query("DELETE FROM folders WHERE path = :path")
    suspend fun delete(path: String)
}