package com.IhorHliebov.server.repository.reports;


import com.IhorHliebov.server.model.reports.Report;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ReportRepository extends MongoRepository<Report, String> {
//
//    @Query("запрос в базу данних")
//    boolean methodWithCustomQueryToDB();
//
}
