package com.sante.priceindex.room;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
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
public final class CalculationReportDao_Impl implements CalculationReportDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CalculationReportEntity> __insertionAdapterOfCalculationReportEntity;

  private final EntityDeletionOrUpdateAdapter<CalculationReportEntity> __deletionAdapterOfCalculationReportEntity;

  public CalculationReportDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCalculationReportEntity = new EntityInsertionAdapter<CalculationReportEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `calculation_reports` (`id`,`productName`,`effectiveCost`,`recommendedRetailPrice`,`expectedProfit`,`grossSales`,`netProfit`,`totalCost`,`quantity`,`savedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CalculationReportEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getProductName());
        statement.bindDouble(3, entity.getEffectiveCost());
        statement.bindDouble(4, entity.getRecommendedRetailPrice());
        statement.bindDouble(5, entity.getExpectedProfit());
        statement.bindDouble(6, entity.getGrossSales());
        statement.bindDouble(7, entity.getNetProfit());
        statement.bindDouble(8, entity.getTotalCost());
        statement.bindDouble(9, entity.getQuantity());
        statement.bindLong(10, entity.getSavedAt());
      }
    };
    this.__deletionAdapterOfCalculationReportEntity = new EntityDeletionOrUpdateAdapter<CalculationReportEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `calculation_reports` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CalculationReportEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final CalculationReportEntity report,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCalculationReportEntity.insertAndReturnId(report);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final CalculationReportEntity report,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCalculationReportEntity.handle(report);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CalculationReportEntity>> observeReports() {
    final String _sql = "SELECT * FROM calculation_reports ORDER BY savedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"calculation_reports"}, new Callable<List<CalculationReportEntity>>() {
      @Override
      @NonNull
      public List<CalculationReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfEffectiveCost = CursorUtil.getColumnIndexOrThrow(_cursor, "effectiveCost");
          final int _cursorIndexOfRecommendedRetailPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "recommendedRetailPrice");
          final int _cursorIndexOfExpectedProfit = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedProfit");
          final int _cursorIndexOfGrossSales = CursorUtil.getColumnIndexOrThrow(_cursor, "grossSales");
          final int _cursorIndexOfNetProfit = CursorUtil.getColumnIndexOrThrow(_cursor, "netProfit");
          final int _cursorIndexOfTotalCost = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCost");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfSavedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "savedAt");
          final List<CalculationReportEntity> _result = new ArrayList<CalculationReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CalculationReportEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final double _tmpEffectiveCost;
            _tmpEffectiveCost = _cursor.getDouble(_cursorIndexOfEffectiveCost);
            final double _tmpRecommendedRetailPrice;
            _tmpRecommendedRetailPrice = _cursor.getDouble(_cursorIndexOfRecommendedRetailPrice);
            final double _tmpExpectedProfit;
            _tmpExpectedProfit = _cursor.getDouble(_cursorIndexOfExpectedProfit);
            final double _tmpGrossSales;
            _tmpGrossSales = _cursor.getDouble(_cursorIndexOfGrossSales);
            final double _tmpNetProfit;
            _tmpNetProfit = _cursor.getDouble(_cursorIndexOfNetProfit);
            final double _tmpTotalCost;
            _tmpTotalCost = _cursor.getDouble(_cursorIndexOfTotalCost);
            final double _tmpQuantity;
            _tmpQuantity = _cursor.getDouble(_cursorIndexOfQuantity);
            final long _tmpSavedAt;
            _tmpSavedAt = _cursor.getLong(_cursorIndexOfSavedAt);
            _item = new CalculationReportEntity(_tmpId,_tmpProductName,_tmpEffectiveCost,_tmpRecommendedRetailPrice,_tmpExpectedProfit,_tmpGrossSales,_tmpNetProfit,_tmpTotalCost,_tmpQuantity,_tmpSavedAt);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
