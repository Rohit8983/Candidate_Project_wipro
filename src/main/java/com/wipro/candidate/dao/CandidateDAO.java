package com.wipro.candidate.dao;

import java.sql.*;
import java.util.ArrayList;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.util.DBUtil;

public class CandidateDAO {

    public String addCandidate(CandidateBean c) {
        try {
            Connection con = DBUtil.getDBConn();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO candidate_tbl VALUES(?,?,?,?,?,?,?)"
            );
            ps.setString(1, c.getId());
            ps.setString(2, c.getName());
            ps.setInt(3, c.getM1());
            ps.setInt(4, c.getM2());
            ps.setInt(5, c.getM3());
            ps.setString(6, c.getResult());
            ps.setString(7, c.getGrade());

            int rows = ps.executeUpdate();
            con.close();

            if (rows > 0) return "SUCCESS";
            else return "FAIL";

        } catch (Exception e) {
            return "FAIL";
        }
    }

    public String generateCandidateId(String name) {
        String id = "";
        try {
            Connection con = DBUtil.getDBConn();
            Statement st = con.createStatement();

            st.executeUpdate("INSERT INTO candid_seq VALUES(NULL)");
            ResultSet rs = st.executeQuery("SELECT MAX(seq) FROM candid_seq");

            if (rs.next()) {
                int seq = rs.getInt(1);
                id = name.substring(0, 2).toUpperCase() + seq;
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return id;
    }

    public ArrayList<CandidateBean> getByResult(String criteria) {
        ArrayList<CandidateBean> list = new ArrayList<>();
        try {
            Connection con = DBUtil.getDBConn();
            String sql;

            if (criteria.contains("ALL"))
                sql = "SELECT * FROM candidate_tbl";
            else
                sql = "SELECT * FROM candidate_tbl WHERE result=?";

            PreparedStatement ps = con.prepareStatement(sql);

            if (!criteria.contains("ALL"))
                ps.setString(1, criteria);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CandidateBean c = new CandidateBean();
                c.setId(rs.getString(1));
                c.setName(rs.getString(2));
                c.setM1(rs.getInt(3));
                c.setM2(rs.getInt(4));
                c.setM3(rs.getInt(5));
                c.setResult(rs.getString(6));
                c.setGrade(rs.getString(7));
                list.add(c);
            }

            con.close();
            if (list.size() == 0) return null;
            return list;

        } catch (Exception e) {
            return null;
        }
    }
}
