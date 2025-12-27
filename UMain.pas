unit UMain;

interface

uses
  Winapi.Windows, Winapi.Messages, System.SysUtils, System.Variants, System.Classes, Vcl.Graphics,
  Vcl.Controls, Vcl.Forms, Vcl.Dialogs, Vcl.Menus, Vcl.ComCtrls,
  Vcl.Imaging.jpeg, Vcl.ExtCtrls, Vcl.ToolWin;

type
  TfrmMain = class(TForm)
    MainMenu1: TMainMenu;
    MasterData1: TMenuItem;
    ransaksiData1: TMenuItem;
    Reporting1: TMenuItem;
    Barang1: TMenuItem;
    Supplier1: TMenuItem;
    Customer1: TMenuItem;
    Unit1: TMenuItem;
    Pembelian1: TMenuItem;
    Penjualan1: TMenuItem;
    ReportPenjualan1: TMenuItem;
    ReportPembelian1: TMenuItem;
    StatusBar1: TStatusBar;
    StatusBar2: TStatusBar;
    ToolBar1: TToolBar;
    ToolButton1: TToolButton;
    ToolButton2: TToolButton;
    ToolButton3: TToolButton;
    ToolButton4: TToolButton;
    ToolButton5: TToolButton;
    ToolButton6: TToolButton;
    ToolButton7: TToolButton;
    ToolButton8: TToolButton;
    ToolButton9: TToolButton;
    ToolButton10: TToolButton;
    Image1: TImage;
  private
    { Private declarations }
  public
    { Public declarations }
  end;

var
  frmMain: TfrmMain;

implementation

{$R *.dfm}

end.
