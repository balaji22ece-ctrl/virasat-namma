package com.virasatnamma.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SiteDao_Impl implements SiteDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SiteEntity> __insertionAdapterOfSiteEntity;

  private final EntityDeletionOrUpdateAdapter<SiteEntity> __deletionAdapterOfSiteEntity;

  private final EntityDeletionOrUpdateAdapter<SiteEntity> __updateAdapterOfSiteEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearAllSites;

  public SiteDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSiteEntity = new EntityInsertionAdapter<SiteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `sites` (`id`,`name`,`descriptionEn`,`descriptionKn`,`shortDescription`,`imageUrl`,`audioUrl`,`latitude`,`longitude`,`hiddenFacts`,`category`,`yearEstablished`,`visitCount`,`rating`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SiteEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getDescriptionEn() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescriptionEn());
        }
        if (entity.getDescriptionKn() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getDescriptionKn());
        }
        if (entity.getShortDescription() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getShortDescription());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getImageUrl());
        }
        if (entity.getAudioUrl() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getAudioUrl());
        }
        statement.bindDouble(8, entity.getLatitude());
        statement.bindDouble(9, entity.getLongitude());
        if (entity.getHiddenFacts() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getHiddenFacts());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getCategory());
        }
        statement.bindLong(12, entity.getYearEstablished());
        statement.bindLong(13, entity.getVisitCount());
        statement.bindDouble(14, entity.getRating());
        statement.bindLong(15, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfSiteEntity = new EntityDeletionOrUpdateAdapter<SiteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `sites` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SiteEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfSiteEntity = new EntityDeletionOrUpdateAdapter<SiteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `sites` SET `id` = ?,`name` = ?,`descriptionEn` = ?,`descriptionKn` = ?,`shortDescription` = ?,`imageUrl` = ?,`audioUrl` = ?,`latitude` = ?,`longitude` = ?,`hiddenFacts` = ?,`category` = ?,`yearEstablished` = ?,`visitCount` = ?,`rating` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SiteEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getDescriptionEn() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescriptionEn());
        }
        if (entity.getDescriptionKn() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getDescriptionKn());
        }
        if (entity.getShortDescription() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getShortDescription());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getImageUrl());
        }
        if (entity.getAudioUrl() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getAudioUrl());
        }
        statement.bindDouble(8, entity.getLatitude());
        statement.bindDouble(9, entity.getLongitude());
        if (entity.getHiddenFacts() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getHiddenFacts());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getCategory());
        }
        statement.bindLong(12, entity.getYearEstablished());
        statement.bindLong(13, entity.getVisitCount());
        statement.bindDouble(14, entity.getRating());
        statement.bindLong(15, entity.getCreatedAt());
        if (entity.getId() == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.getId());
        }
      }
    };
    this.__preparedStmtOfClearAllSites = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM sites";
        return _query;
      }
    };
  }

  @Override
  public Object insertSites(final List<SiteEntity> sites,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSiteEntity.insert(sites);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertSite(final SiteEntity site, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSiteEntity.insert(site);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteSite(final SiteEntity site, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfSiteEntity.handle(site);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSite(final SiteEntity site, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSiteEntity.handle(site);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAllSites(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAllSites.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClearAllSites.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SiteEntity>> getAllSites() {
    final String _sql = "SELECT * FROM sites ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sites"}, new Callable<List<SiteEntity>>() {
      @Override
      @NonNull
      public List<SiteEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionKn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionKn");
          final int _cursorIndexOfShortDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "shortDescription");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "audioUrl");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfHiddenFacts = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenFacts");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfYearEstablished = CursorUtil.getColumnIndexOrThrow(_cursor, "yearEstablished");
          final int _cursorIndexOfVisitCount = CursorUtil.getColumnIndexOrThrow(_cursor, "visitCount");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<SiteEntity> _result = new ArrayList<SiteEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SiteEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpDescriptionEn;
            if (_cursor.isNull(_cursorIndexOfDescriptionEn)) {
              _tmpDescriptionEn = null;
            } else {
              _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            }
            final String _tmpDescriptionKn;
            if (_cursor.isNull(_cursorIndexOfDescriptionKn)) {
              _tmpDescriptionKn = null;
            } else {
              _tmpDescriptionKn = _cursor.getString(_cursorIndexOfDescriptionKn);
            }
            final String _tmpShortDescription;
            if (_cursor.isNull(_cursorIndexOfShortDescription)) {
              _tmpShortDescription = null;
            } else {
              _tmpShortDescription = _cursor.getString(_cursorIndexOfShortDescription);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpAudioUrl;
            if (_cursor.isNull(_cursorIndexOfAudioUrl)) {
              _tmpAudioUrl = null;
            } else {
              _tmpAudioUrl = _cursor.getString(_cursorIndexOfAudioUrl);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final String _tmpHiddenFacts;
            if (_cursor.isNull(_cursorIndexOfHiddenFacts)) {
              _tmpHiddenFacts = null;
            } else {
              _tmpHiddenFacts = _cursor.getString(_cursorIndexOfHiddenFacts);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final int _tmpYearEstablished;
            _tmpYearEstablished = _cursor.getInt(_cursorIndexOfYearEstablished);
            final int _tmpVisitCount;
            _tmpVisitCount = _cursor.getInt(_cursorIndexOfVisitCount);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new SiteEntity(_tmpId,_tmpName,_tmpDescriptionEn,_tmpDescriptionKn,_tmpShortDescription,_tmpImageUrl,_tmpAudioUrl,_tmpLatitude,_tmpLongitude,_tmpHiddenFacts,_tmpCategory,_tmpYearEstablished,_tmpVisitCount,_tmpRating,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getSiteById(final String id, final Continuation<? super SiteEntity> $completion) {
    final String _sql = "SELECT * FROM sites WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SiteEntity>() {
      @Override
      @Nullable
      public SiteEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionKn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionKn");
          final int _cursorIndexOfShortDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "shortDescription");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "audioUrl");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfHiddenFacts = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenFacts");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfYearEstablished = CursorUtil.getColumnIndexOrThrow(_cursor, "yearEstablished");
          final int _cursorIndexOfVisitCount = CursorUtil.getColumnIndexOrThrow(_cursor, "visitCount");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final SiteEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpDescriptionEn;
            if (_cursor.isNull(_cursorIndexOfDescriptionEn)) {
              _tmpDescriptionEn = null;
            } else {
              _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            }
            final String _tmpDescriptionKn;
            if (_cursor.isNull(_cursorIndexOfDescriptionKn)) {
              _tmpDescriptionKn = null;
            } else {
              _tmpDescriptionKn = _cursor.getString(_cursorIndexOfDescriptionKn);
            }
            final String _tmpShortDescription;
            if (_cursor.isNull(_cursorIndexOfShortDescription)) {
              _tmpShortDescription = null;
            } else {
              _tmpShortDescription = _cursor.getString(_cursorIndexOfShortDescription);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpAudioUrl;
            if (_cursor.isNull(_cursorIndexOfAudioUrl)) {
              _tmpAudioUrl = null;
            } else {
              _tmpAudioUrl = _cursor.getString(_cursorIndexOfAudioUrl);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final String _tmpHiddenFacts;
            if (_cursor.isNull(_cursorIndexOfHiddenFacts)) {
              _tmpHiddenFacts = null;
            } else {
              _tmpHiddenFacts = _cursor.getString(_cursorIndexOfHiddenFacts);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final int _tmpYearEstablished;
            _tmpYearEstablished = _cursor.getInt(_cursorIndexOfYearEstablished);
            final int _tmpVisitCount;
            _tmpVisitCount = _cursor.getInt(_cursorIndexOfVisitCount);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new SiteEntity(_tmpId,_tmpName,_tmpDescriptionEn,_tmpDescriptionKn,_tmpShortDescription,_tmpImageUrl,_tmpAudioUrl,_tmpLatitude,_tmpLongitude,_tmpHiddenFacts,_tmpCategory,_tmpYearEstablished,_tmpVisitCount,_tmpRating,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SiteEntity>> getSitesByCategory(final String category) {
    final String _sql = "SELECT * FROM sites WHERE category = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (category == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, category);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sites"}, new Callable<List<SiteEntity>>() {
      @Override
      @NonNull
      public List<SiteEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionKn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionKn");
          final int _cursorIndexOfShortDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "shortDescription");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "audioUrl");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfHiddenFacts = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenFacts");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfYearEstablished = CursorUtil.getColumnIndexOrThrow(_cursor, "yearEstablished");
          final int _cursorIndexOfVisitCount = CursorUtil.getColumnIndexOrThrow(_cursor, "visitCount");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<SiteEntity> _result = new ArrayList<SiteEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SiteEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpDescriptionEn;
            if (_cursor.isNull(_cursorIndexOfDescriptionEn)) {
              _tmpDescriptionEn = null;
            } else {
              _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            }
            final String _tmpDescriptionKn;
            if (_cursor.isNull(_cursorIndexOfDescriptionKn)) {
              _tmpDescriptionKn = null;
            } else {
              _tmpDescriptionKn = _cursor.getString(_cursorIndexOfDescriptionKn);
            }
            final String _tmpShortDescription;
            if (_cursor.isNull(_cursorIndexOfShortDescription)) {
              _tmpShortDescription = null;
            } else {
              _tmpShortDescription = _cursor.getString(_cursorIndexOfShortDescription);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpAudioUrl;
            if (_cursor.isNull(_cursorIndexOfAudioUrl)) {
              _tmpAudioUrl = null;
            } else {
              _tmpAudioUrl = _cursor.getString(_cursorIndexOfAudioUrl);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final String _tmpHiddenFacts;
            if (_cursor.isNull(_cursorIndexOfHiddenFacts)) {
              _tmpHiddenFacts = null;
            } else {
              _tmpHiddenFacts = _cursor.getString(_cursorIndexOfHiddenFacts);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final int _tmpYearEstablished;
            _tmpYearEstablished = _cursor.getInt(_cursorIndexOfYearEstablished);
            final int _tmpVisitCount;
            _tmpVisitCount = _cursor.getInt(_cursorIndexOfVisitCount);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new SiteEntity(_tmpId,_tmpName,_tmpDescriptionEn,_tmpDescriptionKn,_tmpShortDescription,_tmpImageUrl,_tmpAudioUrl,_tmpLatitude,_tmpLongitude,_tmpHiddenFacts,_tmpCategory,_tmpYearEstablished,_tmpVisitCount,_tmpRating,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object searchSites(final String query,
      final Continuation<? super List<SiteEntity>> $completion) {
    final String _sql = "SELECT * FROM sites WHERE name LIKE ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SiteEntity>>() {
      @Override
      @NonNull
      public List<SiteEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionKn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionKn");
          final int _cursorIndexOfShortDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "shortDescription");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "audioUrl");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfHiddenFacts = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenFacts");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfYearEstablished = CursorUtil.getColumnIndexOrThrow(_cursor, "yearEstablished");
          final int _cursorIndexOfVisitCount = CursorUtil.getColumnIndexOrThrow(_cursor, "visitCount");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<SiteEntity> _result = new ArrayList<SiteEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SiteEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpDescriptionEn;
            if (_cursor.isNull(_cursorIndexOfDescriptionEn)) {
              _tmpDescriptionEn = null;
            } else {
              _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            }
            final String _tmpDescriptionKn;
            if (_cursor.isNull(_cursorIndexOfDescriptionKn)) {
              _tmpDescriptionKn = null;
            } else {
              _tmpDescriptionKn = _cursor.getString(_cursorIndexOfDescriptionKn);
            }
            final String _tmpShortDescription;
            if (_cursor.isNull(_cursorIndexOfShortDescription)) {
              _tmpShortDescription = null;
            } else {
              _tmpShortDescription = _cursor.getString(_cursorIndexOfShortDescription);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpAudioUrl;
            if (_cursor.isNull(_cursorIndexOfAudioUrl)) {
              _tmpAudioUrl = null;
            } else {
              _tmpAudioUrl = _cursor.getString(_cursorIndexOfAudioUrl);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final String _tmpHiddenFacts;
            if (_cursor.isNull(_cursorIndexOfHiddenFacts)) {
              _tmpHiddenFacts = null;
            } else {
              _tmpHiddenFacts = _cursor.getString(_cursorIndexOfHiddenFacts);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final int _tmpYearEstablished;
            _tmpYearEstablished = _cursor.getInt(_cursorIndexOfYearEstablished);
            final int _tmpVisitCount;
            _tmpVisitCount = _cursor.getInt(_cursorIndexOfVisitCount);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new SiteEntity(_tmpId,_tmpName,_tmpDescriptionEn,_tmpDescriptionKn,_tmpShortDescription,_tmpImageUrl,_tmpAudioUrl,_tmpLatitude,_tmpLongitude,_tmpHiddenFacts,_tmpCategory,_tmpYearEstablished,_tmpVisitCount,_tmpRating,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getSiteCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM sites";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
