package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class RoomCategory {
   @Id
   @GeneratedValue(strategy=GenerationType.IDENTITY)
   private int categoryId;
   private String categoryName;
   public RoomCategory(){
   }
   public RoomCategory(int categoryId,String categoryName){
      this.categoryId=categoryId;
      this.categoryName=categoryName;
   }

   public int getCategoryId(){
      return categoryId;
   }
   public String getCategoryName(){
      return categoryName;
   }

   public void setCategoryId(int categoryId){
      this.categoryId=categoryId;
   }
   public void setCategoryName(String categoryName){
      this.categoryName=categoryName;
   }

}
  