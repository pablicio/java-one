import http from "k6/http";
import { check } from "k6";
import { uuidv4 } from
    "https://jslib.k6.io/k6-utils/1.4.0/index.js";

export const options = {
  scenarios: {
    compra: {
      executor: "ramping-arrival-rate",
      startRate: 60, timeUnit: "1m",
      preAllocatedVUs: 200,
      stages: [
        { target: 600, duration: "5m" },
        { target: 600, duration: "20m" },
        { target: 0, duration: "2m" },
      ],
    },
  },
  thresholds: {
    "http_req_duration{name:confirm}": ["p(99)<100"],
    "http_req_failed{name:confirm}": ["rate<0.01"],
  },
};

export default function () {
  const pedido = criarCarrinho();
  const res = http.post(
    `${__ENV.BASE}/orders/${pedido}/confirm`, null, {
      headers: { "Idempotency-Key": uuidv4() },
      tags: { name: "confirm" },
    });
  check(res, { "201": (r) => r.status === 201 });
}
