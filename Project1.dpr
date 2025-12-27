program Project1;

uses
  Vcl.Forms,
  UMain in 'UMain.pas' {frmMain},
  UMasterData in 'UMasterData.pas' {Form1},
  UDM in 'UDM.pas' {DM: TDataModule};

{$R *.res}

begin
  Application.Initialize;
  Application.MainFormOnTaskbar := True;
  Application.CreateForm(TfrmMain, frmMain);
  Application.CreateForm(TForm1, Form1);
  Application.CreateForm(TDM, DM);
  Application.Run;
end.
