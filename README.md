# 农业用具检验 LIMS（滴灌带示例）

本仓库提供一个面向“委托检验 + 监督抽查”的 LIMS 平台设计与 Java 后端示例。

## 目录
- `docs/architecture.md`：总体架构、流程、实施路线。
- `docs/schema.sql`：核心数据库表结构示例。
- `backend`：Spring Boot 规则计算服务（滴灌带项目）。
- `frontend/README.md`：简体中文界面规划。

## 后端启动
```bash
cd backend
mvn spring-boot:run
```

## 滴灌带自动判定接口
`POST /api/v1/projects/drip-irrigation-belt/evaluate`

示例请求：
```json
{
  "sampleCode": "DY-2026-001",
  "nominalInnerDiameter": 16.0,
  "measuredInnerDiameter": 16.3,
  "nominalWallThickness": 0.20,
  "measuredWallThickness": 0.19,
  "burstPressureBeforeAging": 3.8,
  "burstPressureAfterAging": 3.7,
  "flowRateCv": 5.0,
  "flowRateDeviation": -4.0
}
```
