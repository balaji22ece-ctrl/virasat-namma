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
public final class CheckInDao_Impl implements CheckInDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CheckInEntity> __insertionAdapterOfCheckInEntity;

  private final EntityDeletionOrUpdateAdapter<CheckInEntity> __deletionAdapterOfCheckInEntity;

  private final EntityDeletionOrUpdateAdapter<CheckInEntity> __updateAdapterOfCheckInEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearAllCheckIns;

  public CheckInDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCheckInEntity = new EntityInsertionAdapter<CheckInEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `check_ins` (`id`,`siteId`,`siteName`,`siteImageUrl`,`timestamp`,`synced`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CheckInEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getSiteId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getSiteId());
        }
        if (entity.getSiteName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getSiteName());
        }
        if (entity.getSiteImageUrl() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getSiteImageUrl());
        }
        statement.bindLong(5, entity.getTimestamp());
        final int _tmp = entity.getSynced() ? 1 : 0;
        statement.bindLong(6, _tmp);
      }
    };
    this.__deletionAdapterOfCheckInEntity = new EntityDeletionOrUpdateAdapter<CheckInEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `check_ins` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CheckInEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfCheckInEntity = new EntityDeletionOrUpdateAdapter<CheckInEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `check_ins` SET `id` = ?,`siteId` = ?,`siteName` = ?,`siteImageUrl` = ?,`timestamp` = ?,`synced` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CheckInEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getSiteId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getSiteId());
        }
        if (entity.getSiteName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getSiteName());
        }
        if (entity.getSiteImageUrl() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getSiteImageUrl());
        }
        statement.bindLong(5, entity.getTimestamp());
        final int _tmp = entity.getSynced() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindLong(7, entity.getId());
      }
    };
    this.__preparedStmtOfClearAllCheckIns = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM check_ins";
        return _query;
      }
    };
  }

  @Override
  public Object insertCheckIn(final CheckInEntity checkIn,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCheckInEntity.insert(checkIn);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteCheckIn(final CheckInEntity checkIn,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCheckInEntity.handle(checkIn);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateCheckIn(final CheckInEntity checkIn,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCheckInEntity.handle(checkIn);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAllCheckIns(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAllCheckIns.acquire();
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
          __preparedStmtOfClearAllCheckIns.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CheckInEntity>> getAllCheckIns() {
    final String _sql = "SELECT * FROM check_ins ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"check_ins"}, new Callable<List<CheckInEntity>>() {
      @Override
      @NonNull
      public List<CheckInEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSiteId = CursorUtil.getColumnIndexOrThrow(_cursor, "siteId");
          final int _cursorIndexOfSiteName = CursorUtil.getColumnIndexOrThrow(_cursor, "siteName");
          final int _cursorIndexOfSiteImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "siteImageUrl");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
          final List<CheckInEntity> _result = new ArrayList<CheckInEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CheckInEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSiteId;
            if (_cursor.isNull(_cursorIndexOfSiteId)) {
              _tmpSiteId = null;
            } else {
              _tmpSiteId = _cursor.getString(_cursorIndexOfSiteId);
            }
            final String _tmpSiteName;
            if (_cursor.isNull(_cursorIndexOfSiteName)) {
              _tmpSiteName = null;
            } else {
              _tmpSiteName = _cursor.getString(_cursorIndexOfSiteName);
            }
            final String _tmpSiteImageUrl;
            if (_cursor.isNull(_cursorIndexOfSiteImageUrl)) {
              _tmpSiteImageUrl = null;
            } else {
              _tmpSiteImageUrl = _cursor.getString(_cursorIndexOfSiteImageUrl);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final boolean _tmpSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSynced);
            _tmpSynced = _tmp != 0;
            _item = new CheckInEntity(_tmpId,_tmpSiteId,_tmpSiteName,_tmpSiteImageUrl,_tmpTimestamp,_tmpSynced);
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
  public Object getLatestCheckInForSite(final String siteId,
      final Continuation<? super CheckInEntity> $completion) {
    final String _sql = "SELECT * FROM check_ins WHERE siteId = ? ORDER BY timestamp DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (siteId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, siteId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CheckInEntity>() {
      @Override
      @Nullable
      public CheckInEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSiteId = CursorUtil.getColumnIndexOrThrow(_cursor, "siteId");
          final int _cursorIndexOfSiteName = CursorUtil.getColumnIndexOrThrow(_cursor, "siteName");
          final int _cursorIndexOfSiteImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "siteImageUrl");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
          final CheckInEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSiteId;
            if (_cursor.isNull(_cursorIndexOfSiteId)) {
              _tmpSiteId = null;
            } else {
              _tmpSiteId = _cursor.getString(_cursorIndexOfSiteId);
            }
            final String _tmpSiteName;
            if (_cursor.isNull(_cursorIndexOfSiteName)) {
              _tmpSiteName = null;
            } else {
              _tmpSiteName = _cursor.getString(_cursorIndexOfSiteName);
            }
            final String _tmpSiteImageUrl;
            if (_cursor.isNull(_cursorIndexOfSiteImageUrl)) {
              _tmpSiteImageUrl = null;
            } else {
              _tmpSiteImageUrl = _cursor.getString(_cursorIndexOfSiteImageUrl);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final boolean _tmpSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSynced);
            _tmpSynced = _tmp != 0;
            _result = new CheckInEntity(_tmpId,_tmpSiteId,_tmpSiteName,_tmpSiteImageUrl,_tmpTimestamp,_tmpSynced);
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
  public Object getCheckInsForSite(final String siteId,
      final Continuation<? super List<CheckInEntity>> $completion) {
    final String _sql = "SELECT * FROM check_ins WHERE siteId = ? ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (siteId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, siteId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CheckInEntity>>() {
      @Override
      @NonNull
      public List<CheckInEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSiteId = CursorUtil.getColumnIndexOrThrow(_cursor, "siteId");
          final int _cursorIndexOfSiteName = CursorUtil.getColumnIndexOrThrow(_cursor, "siteName");
          final int _cursorIndexOfSiteImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "siteImageUrl");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
          final List<CheckInEntity> _result = new ArrayList<CheckInEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CheckInEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSiteId;
            if (_cursor.isNull(_cursorIndexOfSiteId)) {
              _tmpSiteId = null;
            } else {
              _tmpSiteId = _cursor.getString(_cursorIndexOfSiteId);
            }
            final String _tmpSiteName;
            if (_cursor.isNull(_cursorIndexOfSiteName)) {
              _tmpSiteName = null;
            } else {
              _tmpSiteName = _cursor.getString(_cursorIndexOfSiteName);
            }
            final String _tmpSiteImageUrl;
            if (_cursor.isNull(_cursorIndexOfSiteImageUrl)) {
              _tmpSiteImageUrl = null;
            } else {
              _tmpSiteImageUrl = _cursor.getString(_cursorIndexOfSiteImageUrl);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final boolean _tmpSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSynced);
            _tmpSynced = _tmp != 0;
            _item = new CheckInEntity(_tmpId,_tmpSiteId,_tmpSiteName,_tmpSiteImageUrl,_tmpTimestamp,_tmpSynced);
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
  public Object getVisitedSiteIds(final Continuation<? super List<String>> $completion) {
    final String _sql = "SELECT DISTINCT siteId FROM check_ins";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<String>>() {
      @Override
      @NonNull
      public List<String> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<String> _result = new ArrayList<String>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final String _item;
            if (_cursor.isNull(0)) {
              _item = null;
            } else {
              _item = _cursor.getString(0);
            }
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
  public Object getVisitedSitesCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(DISTINCT siteId) FROM check_ins";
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

  @Override
  public Object getUnsyncedCheckIns(final Continuation<? super List<CheckInEntity>> $completion) {
    final String _sql = "SELECT * FROM check_ins WHERE synced = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CheckInEntity>>() {
      @Override
      @NonNull
      public List<CheckInEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSiteId = CursorUtil.getColumnIndexOrThrow(_cursor, "siteId");
          final int _cursorIndexOfSiteName = CursorUtil.getColumnIndexOrThrow(_cursor, "siteName");
          final int _cursorIndexOfSiteImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "siteImageUrl");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "synced");
          final List<CheckInEntity> _result = new ArrayList<CheckInEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CheckInEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSiteId;
            if (_cursor.isNull(_cursorIndexOfSiteId)) {
              _tmpSiteId = null;
            } else {
              _tmpSiteId = _cursor.getString(_cursorIndexOfSiteId);
            }
            final String _tmpSiteName;
            if (_cursor.isNull(_cursorIndexOfSiteName)) {
              _tmpSiteName = null;
            } else {
              _tmpSiteName = _cursor.getString(_cursorIndexOfSiteName);
            }
            final String _tmpSiteImageUrl;
            if (_cursor.isNull(_cursorIndexOfSiteImageUrl)) {
              _tmpSiteImageUrl = null;
            } else {
              _tmpSiteImageUrl = _cursor.getString(_cursorIndexOfSiteImageUrl);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final boolean _tmpSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSynced);
            _tmpSynced = _tmp != 0;
            _item = new CheckInEntity(_tmpId,_tmpSiteId,_tmpSiteName,_tmpSiteImageUrl,_tmpTimestamp,_tmpSynced);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
