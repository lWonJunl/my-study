-- 제품별 월간 매출 테이블 생성
CREATE TABLE monthly_sales (
    product VARCHAR(20),
    sale_month INT,
    amount INT
);

-- 실습 데이터 입력
INSERT INTO monthly_sales VALUES
('A', 1, 100),
('A', 2, 150),
('A', 3, 120),
('B', 1, 200),
('B', 2, 250),
('B', 3, 180);

-- LAG()를 이용한 제품별 이전 매출 및 매출 차이 조회
SELECT product,
    sale_month,
    amount,
    -- 제품별 이전 월 매출 조회
    LAG(amount) OVER (
        PARTITION BY product
        ORDER BY sale_month
    ) AS prev_amount,
    -- 이전 월과의 매출 차이 계산
    -- 이전 매출이 없으면 0으로 처리
    COALESCE(
        amount - LAG(amount) OVER (
            PARTITION BY product
            ORDER BY sale_month
        ),
        0
    ) AS difference
FROM monthly_sales
ORDER BY product, sale_month;

-- 실습 테이블 삭제
DROP TABLE monthly_sales;