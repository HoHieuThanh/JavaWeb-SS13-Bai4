Phần 1:
So sánh HQL vs Native SQL
Tiêu chí	            HQL 	            Native SQL
Làm việc với	        Object (Entity)	    Table (DB)
Cú pháp	                from Medicine	    SELECT * FROM medicines
Phụ thuộc DB	        Ít	                Nhiều
Đổi tên cột	            Không ảnh hưởng	    Dễ lỗi
Tính hướng đối tượng	Có	                Không

HQL giúp code ít phụ thuộc DB, dễ maintain, đúng chuẩn OOP