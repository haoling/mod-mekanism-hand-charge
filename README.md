# mod-mekanism-hand-charge

Mekanism の MekaSuit「電力分配ユニット」(Charge Distribution Unit) に、**手に持った物だけ充電する**スイッチを追加する mod です。

- モジュール設定に「手に持った物だけ充電」(`handcharge:hand_only`) が増えます。
- オンにすると「インベントリを充電」はメインハンドとオフハンドのアイテムだけを充電します（インベントリ全体は充電しません）。
- オフ（既定）なら Mekanism 本来の動作のままです。

NeoForge 1.21.1 / Mekanism 10.7 以降が必要です。**サーバーとクライアントの両方**に入れてください。

## 仕組み
Mixin で `ModuleDataBuilder.addConfig` に設定を足し、`ModuleChargeDistributionUnit.tickServer` 内の `chargeInventory` 呼び出しを差し替えています。Mekanism の内部実装に依存するため、大きく更新されたら動作確認が必要です。

## ビルド
`./gradlew build` で `build/libs/handcharge-*.jar` ができます。タグ `v*` の push か Actions の Release 手動実行で Release に jar が付きます。
